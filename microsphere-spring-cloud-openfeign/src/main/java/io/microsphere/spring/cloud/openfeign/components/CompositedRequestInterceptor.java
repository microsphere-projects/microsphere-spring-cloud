/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.microsphere.spring.cloud.openfeign.components;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.cloud.openfeign.FeignClientProperties;
import org.springframework.cloud.openfeign.FeignClientProperties.FeignClientConfiguration;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

import static io.microsphere.collection.CollectionUtils.isNotEmpty;
import static io.microsphere.collection.MapUtils.isNotEmpty;
import static io.microsphere.collection.MapUtils.newHashMap;
import static io.microsphere.collection.SetUtils.newHashSet;
import static io.microsphere.collection.SetUtils.newLinkedHashSet;
import static java.util.Collections.unmodifiableSet;
import static org.springframework.beans.BeanUtils.instantiateClass;

/**
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class CompositedRequestInterceptor implements RequestInterceptor, Refreshable {

    private final BeanFactory beanFactory;

    private final String contextId;

    private final Set<RequestInterceptor> set = newLinkedHashSet();

    /**
     * Constructs a {@link CompositedRequestInterceptor} for the specified Feign client context.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * CompositedRequestInterceptor interceptor =
     *     new CompositedRequestInterceptor("my-client", beanFactory);
     * }</pre>
     *
     * @param contextId   the Feign client context ID
     * @param beanFactory the {@link BeanFactory} for resolving interceptor instances
     */
    public CompositedRequestInterceptor(String contextId, BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
        this.contextId = contextId;
    }

    /**
     * Returns an unmodifiable view of the registered {@link RequestInterceptor} instances.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * Set<RequestInterceptor> interceptors = compositedInterceptor.getRequestInterceptors();
     * }</pre>
     *
     * @return an unmodifiable {@link Set} of registered request interceptors
     */
    public Set<RequestInterceptor> getRequestInterceptors() {
        return unmodifiableSet(set);
    }

    /**
     * Applies all registered {@link RequestInterceptor} instances to the given
     * {@link RequestTemplate} in order.
     * <h4>Example Usage</h4>
     * <pre>{@code
     * RequestTemplate template = new RequestTemplate();
     * compositedInterceptor.apply(template);
     * }</pre>
     *
     * @param template the {@link RequestTemplate} to apply interceptors to
     */
    @Override
    public void apply(RequestTemplate template) {
        synchronized (this.set) {
            set.forEach(requestInterceptor -> requestInterceptor.apply(template));
        }
    }

    /**
     * Adds a {@link RequestInterceptor} to this composite. Returns {@code true} if this
     * is the first interceptor added (i.e., the composite was previously empty).
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * boolean wasFirst = compositedInterceptor.addRequestInterceptor(
     *     template -> template.header("Authorization", "Bearer token"));
     * }</pre>
     *
     * @param requestInterceptor the {@link RequestInterceptor} to add
     * @return {@code true} if this was the first interceptor added, {@code false} otherwise
     */
    public boolean addRequestInterceptor(RequestInterceptor requestInterceptor) {
        synchronized (this.set) {
            boolean isFirst = this.set.isEmpty();
            this.set.add(requestInterceptor);
            return isFirst;
        }
    }

    private RequestInterceptor getInterceptorOrInstantiate(Class<? extends RequestInterceptor> clazz) {
        return getOrInstantiate(clazz);
    }

    /**
     * Refreshes the set of {@link RequestInterceptor} instances by re-reading the
     * {@link FeignClientProperties} configuration for request interceptors, default
     * headers, and default query parameters.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * compositedInterceptor.refresh();
     * }</pre>
     */
    @Override
    public void refresh() {
        FeignClientProperties properties = getOrInstantiate(FeignClientProperties.class);
        Set<Class<RequestInterceptor>> interceptors = newHashSet();
        // Default headers and query parameters
        Map<String, Collection<String>> headers = newHashMap();
        Map<String, Collection<String>> params = newHashMap();

        Map<String, FeignClientConfiguration> config = properties.getConfig();
        FeignClientConfiguration defaultConfiguration = config.get(properties.getDefaultConfig());
        FeignClientConfiguration currentConfiguration = config.get(contextId);

        if (defaultConfiguration != null) {
            addAll(defaultConfiguration::getRequestInterceptors, interceptors);
            putIfAbsent(defaultConfiguration::getDefaultRequestHeaders, headers);
            putIfAbsent(defaultConfiguration::getDefaultQueryParameters, params);
        }
        if (currentConfiguration != null) {
            addAll(currentConfiguration::getRequestInterceptors, interceptors);
            putIfAbsent(currentConfiguration::getDefaultRequestHeaders, headers);
            putIfAbsent(currentConfiguration::getDefaultQueryParameters, params);
        }

        synchronized (this.set) {
            this.set.clear();
            for (Class<RequestInterceptor> interceptorClass : interceptors) {
                set.add(getInterceptorOrInstantiate(interceptorClass));
            }

            if (isNotEmpty(headers))
                set.add(requestTemplate -> {
                    Map<String, Collection<String>> requestHeader = requestTemplate.headers();
                    headers.keySet().forEach(key -> {
                        if (!requestHeader.containsKey(key)) {
                            requestTemplate.header(key, headers.get(key));
                        }
                    });
                });

            if (isNotEmpty(params))
                set.add(requestTemplate -> {
                    Map<String, Collection<String>> requestQueries = requestTemplate.queries();
                    params.keySet().forEach(key -> {
                        if (!requestQueries.containsKey(key)) {
                            requestTemplate.query(key, params.get(key));
                        }
                    });
                });
        }
    }

    /**
     * Adds all elements from the source collection (obtained via the supplier) into the
     * target collection if the source is not empty.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * Collection<String> target = new ArrayList<>();
     * addAll(() -> List.of("a", "b"), target);
     * }</pre>
     *
     * @param <E>            the element type
     * @param sourceSupplier the supplier providing the source collection
     * @param target         the target collection to add elements to
     */
    static <E> void addAll(Supplier<Collection<E>> sourceSupplier, Collection<E> target) {
        Collection<E> source = sourceSupplier.get();
        if (isNotEmpty(source)) {
            source.forEach(target::add);
        }
    }

    /**
     * Retrieves a bean of the given type from the {@link BeanFactory}, falling back to
     * instantiation via the default constructor if the bean is not available.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * FeignClientProperties properties = getOrInstantiate(FeignClientProperties.class);
     * }</pre>
     *
     * @param <T>   the type of the bean
     * @param clazz the class of the bean to retrieve or instantiate
     * @return an instance of the requested type
     */
    <T> T getOrInstantiate(Class<T> clazz) {
        ObjectProvider<T> beanProvider = this.beanFactory.getBeanProvider(clazz);
        return beanProvider.getIfAvailable(() -> instantiateClass(clazz));
    }

    /**
     * Puts all entries from the source map (obtained via the supplier) into the target
     * map if the source is not empty, without overwriting existing keys.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * Map<String, String> target = newHashMap();
     * putIfAbsent(() -> Map.of("key", "value"), target);
     * }</pre>
     *
     * @param <K>            the key type
     * @param <V>            the value type
     * @param sourceSupplier the supplier providing the source map
     * @param target         the target map to add entries to
     */
    static <K, V> void putIfAbsent(Supplier<Map<K, V>> sourceSupplier, Map<K, V> target) {
        Map<K, V> source = sourceSupplier.get();
        if (isNotEmpty(source)) {
            source.forEach(target::putIfAbsent);
        }
    }
}
