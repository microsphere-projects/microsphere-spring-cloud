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
package io.microsphere.spring.cloud.client.event;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.event.ApplicationEventMulticaster;
import org.springframework.context.event.SimpleApplicationEventMulticaster;

import java.util.List;

import static java.util.Collections.unmodifiableList;
import static org.springframework.util.Assert.notEmpty;

/**
 * An event raised when the {@link ServiceInstance instances} of one service has been
 * changed.
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class ServiceInstancesChangedEvent extends ApplicationEvent {

    private final List<ServiceInstance> serviceInstances;

    /**
     * Whether the current event has been processed. Typically, Spring events are based on a synchronous
     * {@link ApplicationEventMulticaster}
     *
     * @see SimpleApplicationEventMulticaster
     */
    private boolean processed = false;

    /**
     * @param serviceName      The name of service that was changed
     * @param serviceInstances all {@link ServiceInstance service instances}
     * @throws IllegalArgumentException if {@code serviceInstances} is null or empty.
     */
    public ServiceInstancesChangedEvent(String serviceName,
                                        List<ServiceInstance> serviceInstances) {
        super(serviceName);
        notEmpty(serviceInstances, () -> "The arguments 'serviceInstances' must not be empty!");
        this.serviceInstances = unmodifiableList(serviceInstances);
    }

    /**
     * @return The name of service that was changed
     */
    public String getServiceName() {
        return (String) getSource();
    }

    /**
     * @return all {@link ServiceInstance service instances}.
     */
    public List<ServiceInstance> getServiceInstances() {
        return serviceInstances;
    }

    /**
     * Marks the current event as processed.
     */
    public void processed() {
        processed = true;
    }

    /**
     * Current event has been processed or not.
     *
     * @return {@code true} if processed, {@code false} otherwise
     */
    public boolean isProcessed() {
        return processed;
    }

}