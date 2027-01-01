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

import io.microsphere.spring.cloud.openfeign.components.NoOpRequestInterceptor;
import io.microsphere.spring.cloud.openfeign.condition.ConditionalOnOpenFeignAvailable;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.cloud.openfeign.FeignBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static io.microsphere.spring.cloud.openfeign.components.NoOpRequestInterceptor.INSTANCE;
import static io.microsphere.spring.cloud.openfeign.constants.FeignConstants.FEIGN_BUILDER_CUSTOMIZER_CLASS_NAME;

/**
 * The Auto-Configuration class for Spring Cloud OpenFeign
 *
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnOpenFeignAvailable
@ConditionalOnClass(name = {
        FEIGN_BUILDER_CUSTOMIZER_CLASS_NAME                                                      // Spring Cloud OpenFeign API
})
@AutoConfigureAfter(name = {
        "org.springframework.cloud.openfeign.FeignAutoConfiguration",                            // Spring Cloud OpenFeign API
})
public class FeignAutoConfiguration {

    /**
     * Creates a {@link FeignBuilderCustomizer} that adds the {@link NoOpRequestInterceptor}
     * as a default request interceptor to every Feign client builder.
     *
     * @return a {@link FeignBuilderCustomizer} that adds the {@link NoOpRequestInterceptor}
     */
    @Bean
    public FeignBuilderCustomizer addDefaultRequestInterceptorCustomizer() {
        return builder -> {
            builder.requestInterceptor(INSTANCE);
        };
    }
}