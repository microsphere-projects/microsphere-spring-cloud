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

import feign.RequestTemplate;
import feign.codec.EncodeException;
import feign.codec.Encoder;
import org.springframework.cloud.context.named.NamedContextFactory;
import org.springframework.cloud.openfeign.FeignClientProperties;
import org.springframework.cloud.openfeign.FeignClientProperties.FeignClientConfiguration;
import org.springframework.cloud.openfeign.FeignClientSpecification;

import java.lang.reflect.Type;

/**
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class DecoratedEncoder extends DecoratedFeignComponent<Encoder> implements Encoder {

    /**
     * Constructs a {@link DecoratedEncoder} wrapping the given {@link Encoder} delegate.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * DecoratedEncoder encoder = new DecoratedEncoder(
     *     "my-client", contextFactory, clientProperties, new Encoder.Default());
     * }</pre>
     *
     * @param contextId        the Feign client context ID
     * @param contextFactory   the {@link NamedContextFactory} for resolving per-client contexts
     * @param clientProperties the {@link FeignClientProperties} for configuration lookup
     * @param delegate         the original {@link Encoder} to delegate to
     */
    public DecoratedEncoder(String contextId, NamedContextFactory<FeignClientSpecification> contextFactory,
                            FeignClientProperties clientProperties, Encoder delegate) {
        super(contextId, contextFactory, clientProperties, delegate);
    }

    /**
     * Returns the configured {@link Encoder} class from {@link FeignClientConfiguration},
     * falling back to {@link Encoder} if not configured.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * Class<? extends Encoder> type = decoratedEncoder.componentType();
     * }</pre>
     *
     * @return the {@link Encoder} component type class
     */
    @Override
    protected Class<? extends Encoder> componentType() {
        Class<Encoder> encoderClass = get(FeignClientConfiguration::getEncoder);
        return encoderClass == null ? Encoder.class : encoderClass;
    }

    /**
     * Encodes the given object into the {@link RequestTemplate} by delegating to the
     * underlying {@link Encoder}.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * decoratedEncoder.encode(myObject, MyObject.class, requestTemplate);
     * }</pre>
     *
     * @param object   the object to encode
     * @param bodyType the body type
     * @param template the {@link RequestTemplate} to encode into
     * @throws EncodeException if encoding fails
     */
    @Override
    public void encode(Object object, Type bodyType, RequestTemplate template) throws EncodeException {
        delegate().encode(object, bodyType, template);
    }
}