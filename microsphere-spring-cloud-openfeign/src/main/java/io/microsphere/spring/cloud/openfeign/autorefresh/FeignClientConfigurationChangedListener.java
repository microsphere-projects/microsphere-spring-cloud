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

package io.microsphere.spring.cloud.openfeign.autorefresh;

import org.springframework.cloud.context.environment.EnvironmentChangeEvent;
import org.springframework.context.ApplicationListener;

import java.util.Map;
import java.util.Set;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toSet;

/**
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @since 1.0.0
 */
public class FeignClientConfigurationChangedListener implements ApplicationListener<EnvironmentChangeEvent> {

    private static final String PREFIX = "spring.cloud.openfeign.client.config.";

    private final FeignComponentRegistry registry;

    /**
     * Constructs a listener that refreshes Feign components when the environment changes.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * FeignComponentRegistry registry = ...;
     * FeignClientConfigurationChangedListener listener =
     *     new FeignClientConfigurationChangedListener(registry);
     * }</pre>
     *
     * @param registry the {@link FeignComponentRegistry} used to refresh affected Feign components
     */
    public FeignClientConfigurationChangedListener(FeignComponentRegistry registry) {
        this.registry = registry;
    }

    /**
     * Handles an {@link EnvironmentChangeEvent} by resolving which Feign clients are affected
     * and triggering a refresh on the corresponding components in the registry.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * // Invoked automatically by the Spring event system
     * listener.onApplicationEvent(environmentChangeEvent);
     * }</pre>
     *
     * @param event the {@link EnvironmentChangeEvent} containing the changed property keys
     */
    @Override
    public void onApplicationEvent(EnvironmentChangeEvent event) {
        Map<String, Set<String>> effectiveClients = resolveChangedClient(event);
        if (!effectiveClients.isEmpty()) {
            effectiveClients.forEach(registry::refresh);
        }
    }

    /**
     * Resolves which Feign client names and their changed configuration keys are affected
     * by the given {@link EnvironmentChangeEvent}.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * Map<String, Set<String>> changed = listener.resolveChangedClient(event);
     * // e.g. {"my-client" -> {"retryer", "decoder"}}
     * }</pre>
     *
     * @param event the {@link EnvironmentChangeEvent} containing the changed property keys
     * @return a map of client names to their changed configuration sub-keys
     */
    protected Map<String, Set<String>> resolveChangedClient(EnvironmentChangeEvent event) {
        Set<String> keys = event.getKeys();
        return keys.stream()
                .filter(str -> str.startsWith(PREFIX))
                .map(str -> str.replace(PREFIX, ""))
                .collect(groupingBy(str -> {
                    int index = str.indexOf(".");
                    return str.substring(0, index);
                }, toSet()));
    }

}