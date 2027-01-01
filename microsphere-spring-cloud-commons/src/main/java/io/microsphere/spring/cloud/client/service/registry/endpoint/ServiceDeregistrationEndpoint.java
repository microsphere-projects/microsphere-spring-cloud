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

package io.microsphere.spring.cloud.client.service.registry.endpoint;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.cloud.client.serviceregistry.AbstractAutoServiceRegistration;
import org.springframework.cloud.client.serviceregistry.ServiceRegistry;

/**
 * The {@link Endpoint @Endpoint} for Service Deregistration
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see AbstractAutoServiceRegistration
 * @see Endpoint
 * @since 1.0.0
 */
@Endpoint(id = "serviceDeregistration")
public class ServiceDeregistrationEndpoint extends AbstractServiceRegistrationEndpoint {

    /**
     * Deregisters the service from the {@link ServiceRegistry} if it is currently running.
     * This is a write operation exposed via the {@code /actuator/serviceDeregistration} endpoint.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * // Via actuator HTTP POST to /actuator/serviceDeregistration
     * ServiceDeregistrationEndpoint endpoint = context.getBean(ServiceDeregistrationEndpoint.class);
     * boolean wasRunning = endpoint.stop();
     * }</pre>
     *
     * @return {@code true} if the service was running before deregistration, {@code false} otherwise
     */
    @WriteOperation
    public boolean stop() {
        boolean isRunning = isRunning();
        if (isRunning) {
            serviceRegistry.deregister(registration);
            if (logger.isInfoEnabled()) {
                logger.info("Service[name : '{}'] is deregistered!", applicationName);
            }
            setRunning(false);
        } else {
            if (logger.isWarnEnabled()) {
                logger.warn("Service[name : '{}'] is not registered, deregistration can't be executed!", applicationName);
            }
        }
        return isRunning;
    }
}