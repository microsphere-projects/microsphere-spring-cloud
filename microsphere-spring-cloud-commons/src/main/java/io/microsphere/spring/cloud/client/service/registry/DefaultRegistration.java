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
package io.microsphere.spring.cloud.client.service.registry;

import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.client.serviceregistry.Registration;

/**
 * Default {@link Registration} implementation for Spring Cloud service instances.
 * <p>
 * This class extends {@link DefaultServiceInstance} and implements the {@link Registration} interface,
 * providing a concrete registration mechanism for services in the Spring Cloud registry.
 *
 * <h2>Example Usage</h2>
 * <pre>{@code
 * // Create a default service instance registration
 * Registration registration = new DefaultRegistration(
 *     "my-service-1",
 *     "my-service",
 *     "localhost",
 *     8080,
 *     true,
 *     Map.of("version", "1.0.0")
 * );
 *
 * // Use the registration to register the service
 * serviceRegistry.register(registration);
 * }</pre>
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see DefaultServiceInstance
 * @see Registration
 * @since 1.0.0
 */
public class DefaultRegistration extends DefaultServiceInstance implements Registration {
}