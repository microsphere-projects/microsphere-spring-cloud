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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.client.ServiceInstance;

import static java.net.URI.create;
import static java.util.Arrays.asList;
import static java.util.UUID.randomUUID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link ServiceInstancesChangedEvent} Test
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see ServiceInstancesChangedEvent
 * @since 1.0.0
 */
class ServiceInstancesChangedEventTest {

    private String serviceName = "testService";

    private ServiceInstancesChangedEvent event;

    private ServiceInstance instance;

    @BeforeEach
    void setUp() {
        this.instance = createInstance(serviceName);
        this.event = new ServiceInstancesChangedEvent(serviceName, asList(instance));
    }

    private ServiceInstance createInstance(String serviceName) {
        DefaultServiceInstance instance = new DefaultServiceInstance();
        instance.setServiceId(serviceName);
        instance.setServiceId(randomUUID().toString());
        instance.setHost("127.0.0.1");
        instance.setPort(8080);
        instance.setUri(create("http://127.0.0.1:8080/info"));
        return instance;
    }

    @Test
    void testGetServiceName() {
        assertEquals(this.serviceName, this.event.getServiceName());
        assertEquals(this.serviceName, this.event.getSource());
    }

    @Test
    void testGetServiceInstances() {
        assertEquals(asList(this.instance), this.event.getServiceInstances());
        assertEquals(this.instance, this.event.getServiceInstances().get(0));
        assertSame(this.instance, this.event.getServiceInstances().get(0));
    }

    @Test
    void testProcessed() {
        assertFalse(this.event.isProcessed());
        this.event.processed();
        assertTrue(this.event.isProcessed());
    }
}