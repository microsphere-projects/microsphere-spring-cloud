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

/**
 * A functional interface for components that support refresh/reload operations.
 * <p>
 * This interface represents objects that can refresh their state or reload their configuration,
 * commonly used in Feign client components that need to adapt to changing configurations.
 *
 * <h2>Example Usage</h2>
 * <pre>{@code
 * // Implement Refreshable for a component that needs refresh capability
 * public class MyFeignClient implements Refreshable {
 *     private Object currentConfig;
 *
 *     @Override
 *     public void refresh() {
 *         // Reload configuration from external source
 *         this.currentConfig = loadNewConfiguration();
 *     }
 * }
 *
 * // Use refresh on any Refreshable component
 * MyFeignClient client = new MyFeignClient();
 * client.refresh(); // Trigger a reload
 * }</pre>
 *
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see DecoratedFeignComponent
 * @since 1.0.0
 */
@FunctionalInterface
public interface Refreshable {

    /**
     * Refreshes the component, typically reloading configuration or resetting internal state.
     * <p>
     * This method is invoked when the component needs to be refreshed, such as when
     * configuration changes are detected or when explicitly triggered by a refresh operation.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * Refreshable myComponent = new MyRefreshableComponent();
     * myComponent.refresh(); // Trigger refresh operation
     * }</pre>
     */
    void refresh();
}