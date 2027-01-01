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

package io.microsphere.spring.cloud.openfeign.autoconfigure;

import io.microsphere.spring.cloud.openfeign.autorefresh.AutoRefreshCapabilityCustomizer;
import io.microsphere.spring.cloud.openfeign.autorefresh.EnableFeignAutoRefresh;
import io.microsphere.spring.cloud.openfeign.autorefresh.EnableFeignAutoRefresh.Marker;
import io.microsphere.spring.cloud.openfeign.autorefresh.FeignClientConfigurationChangedListener;
import io.microsphere.spring.cloud.openfeign.autorefresh.FeignComponentRegistry;
import io.microsphere.spring.cloud.openfeign.condition.ConditionalOnOpenFeignAvailable;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.cloud.openfeign.FeignClientProperties;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;

import static io.microsphere.spring.cloud.openfeign.constants.FeignConstants.FEIGN_CAPABILITY_CLASS_NAME;
import static io.microsphere.spring.cloud.openfeign.constants.FeignConstants.FEIGN_CLIENT_FACTORY_BEAN_CLASS_NAME;

/**
 * The Auto-Configuration class for {@link EnableFeignAutoRefresh}
 *
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see EnableFeignAutoRefresh
 * @since 1.0.0
 */
@ConditionalOnOpenFeignAvailable
@ConditionalOnClass(name = {
        FEIGN_CAPABILITY_CLASS_NAME,                                                             // OpenFeign Core API
        FEIGN_CLIENT_FACTORY_BEAN_CLASS_NAME                                                     // Spring Cloud OpenFeign API
})
@ConditionalOnBean(Marker.class)
@AutoConfigureAfter(name = {
        "org.springframework.cloud.openfeign.FeignAutoConfiguration",                            // Spring Cloud OpenFeign API
        "io.microsphere.spring.cloud.context.named.autoconfigure.SpecificationAutoConfiguration" // Microsphere Spring Cloud Commons API
})
public class FeignClientAutoRefreshAutoConfiguration {

    /**
     * Handles the {@link ApplicationReadyEvent} to register the
     * {@link FeignClientConfigurationChangedListener} after the application is fully initialized.
     *
     * @param event the {@link ApplicationReadyEvent} fired when the application is ready
     */
    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReadyEvent(ApplicationReadyEvent event) {
        // Make sure the FeignClientConfigurationChangedListener is registered after the ConfigurationPropertiesRebinder
        registerFeignClientConfigurationChangedListener(event);
    }

    /**
     * Creates the {@link FeignComponentRegistry} bean that tracks decorated Feign components
     * and supports auto-refresh when configuration properties change.
     *
     * @param clientProperties the {@link FeignClientProperties} providing the default config name
     * @param beanFactory      the {@link BeanFactory} used for component instantiation
     * @return a new {@link FeignComponentRegistry} instance
     */
    @Bean
    @ConditionalOnMissingBean
    public FeignComponentRegistry feignClientRegistry(FeignClientProperties clientProperties, BeanFactory beanFactory) {
        return new FeignComponentRegistry(clientProperties.getDefaultConfig(), beanFactory);
    }

    @Bean
    @ConditionalOnMissingBean
    public AutoRefreshCapabilityCustomizer autoRefreshCapabilityCustomizer() {
        return new AutoRefreshCapabilityCustomizer();
    }

    private void registerFeignClientConfigurationChangedListener(ApplicationReadyEvent event) {
        ConfigurableApplicationContext context = event.getApplicationContext();
        FeignComponentRegistry feignComponentRegistry = context.getBean(FeignComponentRegistry.class);
        context.addApplicationListener(new FeignClientConfigurationChangedListener(feignComponentRegistry));
    }
}