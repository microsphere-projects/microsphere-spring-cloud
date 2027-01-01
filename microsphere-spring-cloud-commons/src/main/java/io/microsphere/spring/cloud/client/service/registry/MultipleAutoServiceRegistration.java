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

import org.springframework.cloud.client.serviceregistry.AbstractAutoServiceRegistration;
import org.springframework.cloud.client.serviceregistry.AutoServiceRegistration;
import org.springframework.cloud.client.serviceregistry.AutoServiceRegistrationProperties;
import org.springframework.cloud.client.serviceregistry.ServiceRegistry;

/**
 * {@link AutoServiceRegistration} for the multiple service registration
 *
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see AutoServiceRegistration
 * @see MultipleRegistration
 * @since 1.0.0
 */
public class MultipleAutoServiceRegistration extends AbstractAutoServiceRegistration<MultipleRegistration> {

    private final AutoServiceRegistrationProperties autoServiceRegistrationProperties;

    private final MultipleRegistration multipleRegistration;

    /**
     * Constructs a new {@link MultipleAutoServiceRegistration} with the specified
     * {@link MultipleRegistration}, {@link ServiceRegistry}, and
     * {@link AutoServiceRegistrationProperties}.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * MultipleRegistration registration = new MultipleRegistration(registrations);
     * ServiceRegistry<MultipleRegistration> serviceRegistry = new InMemoryServiceRegistry();
     * AutoServiceRegistrationProperties properties = new AutoServiceRegistrationProperties();
     * MultipleAutoServiceRegistration autoReg =
     *     new MultipleAutoServiceRegistration(registration, serviceRegistry, properties);
     * }</pre>
     *
     * @param multipleRegistration the {@link MultipleRegistration} to manage
     * @param serviceRegistry      the {@link ServiceRegistry} to delegate to
     * @param properties           the {@link AutoServiceRegistrationProperties} for configuration
     */
    public MultipleAutoServiceRegistration(MultipleRegistration multipleRegistration,
                                           ServiceRegistry<MultipleRegistration> serviceRegistry,
                                           AutoServiceRegistrationProperties properties) {
        super(serviceRegistry, properties);
        this.autoServiceRegistrationProperties = properties;
        this.multipleRegistration = multipleRegistration;
    }

    /**
     * Returns the configuration object for this auto service registration.
     * This implementation always returns {@code null}.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * MultipleAutoServiceRegistration autoReg = ...;
     * Object config = autoReg.getConfiguration(); // null
     * }</pre>
     *
     * @return {@code null}
     */
    @Override
    protected Object getConfiguration() {
        return null;
    }

    /**
     * Determines whether this auto service registration is enabled based on the
     * {@link AutoServiceRegistrationProperties}.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * MultipleAutoServiceRegistration autoReg = ...;
     * boolean enabled = autoReg.isEnabled();
     * }</pre>
     *
     * @return {@code true} if auto service registration is enabled
     */
    @Override
    protected boolean isEnabled() {
        return this.autoServiceRegistrationProperties.isEnabled();
    }

    /**
     * Returns the {@link MultipleRegistration} managed by this auto service registration.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * MultipleAutoServiceRegistration autoReg = ...;
     * MultipleRegistration registration = autoReg.getRegistration();
     * }</pre>
     *
     * @return the {@link MultipleRegistration} instance
     */
    @Override
    protected MultipleRegistration getRegistration() {
        return this.multipleRegistration;
    }

    /**
     * Returns the management {@link MultipleRegistration}, which is the same as
     * the primary registration in this implementation.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * MultipleAutoServiceRegistration autoReg = ...;
     * MultipleRegistration mgmtRegistration = autoReg.getManagementRegistration();
     * }</pre>
     *
     * @return the {@link MultipleRegistration} instance used for management
     */
    @Override
    protected MultipleRegistration getManagementRegistration() {
        return this.multipleRegistration;
    }
}