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

package io.microsphere.spring.cloud.client.service.registry.actuate.autoconfigure;

import io.microsphere.spring.cloud.client.service.registry.endpoint.ServiceDeregistrationEndpoint;
import io.microsphere.spring.cloud.client.service.registry.endpoint.ServiceRegistrationEndpoint;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

/**
 * {@link ServiceRegistrationEndpointAutoConfiguration} Integration Test
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see ServiceRegistrationEndpointAutoConfiguration
 * @since 1.0.0
 */
@SpringBootTest(
        classes = {
                ServiceRegistrationEndpointAutoConfigurationIntegrationTest.class
        },
        webEnvironment = RANDOM_PORT,
        properties = {
                "microsphere.spring.cloud.service-registry.auto-registration.simple.enabled=true",
                "management.endpoint.serviceRegistration.enabled=true",
                "management.endpoint.serviceDeregistration.enabled=true",
        }
)
@EnableAutoConfiguration
class ServiceRegistrationEndpointAutoConfigurationIntegrationTest {

    @Autowired
    private ObjectProvider<ServiceRegistrationEndpoint> serviceRegistrationEndpoint;

    @Autowired
    private ObjectProvider<ServiceDeregistrationEndpoint> serviceDeregistrationEndpoint;

    @Test
    void testEndpoints() {
        assertNotNull(serviceRegistrationEndpoint.getIfAvailable());
        assertNotNull(serviceDeregistrationEndpoint.getIfAvailable());
    }
}