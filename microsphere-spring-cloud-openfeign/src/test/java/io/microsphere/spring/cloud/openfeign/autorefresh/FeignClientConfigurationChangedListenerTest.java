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

import org.junit.jupiter.api.Test;
import org.springframework.cloud.context.environment.EnvironmentChangeEvent;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link FeignClientConfigurationChangedListener} Test
 */
class FeignClientConfigurationChangedListenerTest {

    private static final String PREFIX = "spring.cloud.openfeign.client.config.";

    @Test
    void testResolveChangedClientUsesLongestClientNameAndIgnoresKeysWithoutSubConfig() {
        RecordingRegistry registry = new RecordingRegistry("default", "my", "my.service", "other");
        FeignClientConfigurationChangedListener listener = new FeignClientConfigurationChangedListener(registry);

        EnvironmentChangeEvent event = new EnvironmentChangeEvent(Set.of(
                PREFIX + "my.service.retryer",
                PREFIX + "my.service.encoder",
                PREFIX + "my.service",
                PREFIX + "my.decoder",
                PREFIX + "unknown.retryer",
                PREFIX + "default.request-interceptors[0]",
                "unrelated.key"
        ));

        Map<String, Set<String>> changedClients = listener.resolveChangedClient(event);

        assertEquals(Set.of("retryer", "encoder"), changedClients.get("my.service"));
        assertEquals(Set.of("decoder"), changedClients.get("my"));
        assertEquals(Set.of("request-interceptors[0]"), changedClients.get("default"));
        assertEquals(Set.of("my.service", "my", "default"), changedClients.keySet());
    }

    @Test
    void testResolveChangedClientIgnoresClientNameWithoutSubConfig() {
        RecordingRegistry registry = new RecordingRegistry("default", "my.service");
        FeignClientConfigurationChangedListener listener = new FeignClientConfigurationChangedListener(registry);

        EnvironmentChangeEvent event = new EnvironmentChangeEvent(Set.of(PREFIX + "my.service"));

        assertTrue(listener.resolveChangedClient(event).isEmpty());
    }

    @Test
    void testOnApplicationEventRefreshesOnlyMatchedClients() {
        RecordingRegistry registry = new RecordingRegistry("default", "my", "my.service", "other");
        FeignClientConfigurationChangedListener listener = new FeignClientConfigurationChangedListener(registry);

        EnvironmentChangeEvent event = new EnvironmentChangeEvent(Set.of(
                PREFIX + "my.service.retryer",
                PREFIX + "my.decoder",
                PREFIX + "my.service",
                PREFIX + "other"
        ));

        listener.onApplicationEvent(event);

        assertEquals(Set.of("retryer"), registry.getRefreshed().get("my.service"));
        assertEquals(Set.of("decoder"), registry.getRefreshed().get("my"));
        assertFalse(registry.getRefreshed().containsKey("other"));
    }

    private static class RecordingRegistry extends FeignComponentRegistry {

        private final Set<String> clientNames;

        private final Map<String, Set<String>> refreshed = new LinkedHashMap<>();

        RecordingRegistry(String... clientNames) {
            super("default", null);
            this.clientNames = new HashSet<>(Set.of(clientNames));
        }

        @Override
        public Set<String> getClientNames() {
            return this.clientNames;
        }

        @Override
        public synchronized void refresh(String clientName, Set<String> changedConfigs) {
            this.refreshed.put(clientName, new HashSet<>(changedConfigs));
        }

        Map<String, Set<String>> getRefreshed() {
            return this.refreshed;
        }
    }
}
