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
package io.microsphere.spring.cloud.openfeign.condition;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static io.microsphere.spring.cloud.openfeign.constants.FeignConstants.ENABLED_PROPERTY_NAME;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Indicates that a component is eligible for registration when OpenFeign is enabled.
 * <p>
 * This is a composed annotation that acts as a shortcut for
 * {@code @ConditionalOnProperty(name = "microsphere.spring.cloud.openfeign.enabled", matchIfMissing = true)}.
 *
 * <h2>Example Usage</h2>
 *
 * <h3>Example 1: Conditionally enable a configuration class</h3>
 * <pre>{@code
 * @Configuration
 * @ConditionalOnOpenFeignEnabled
 * public class MyOpenFeignConfiguration {
 *     // Configuration beans
 * }
 * }</pre>
 *
 * <h3>Example 2: Conditionally register a bean</h3>
 * <pre>{@code
 * @Bean
 * @ConditionalOnOpenFeignEnabled
 * public MyService myService() {
 *     return new MyService();
 * }
 * }</pre>
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see ConditionalOnProperty
 * @see ConditionalOnOpenFeignAvailable
 * @since 1.0.0
 */
@Retention(RUNTIME)
@Target({TYPE, METHOD})
@Documented
@ConditionalOnProperty(name = ENABLED_PROPERTY_NAME, matchIfMissing = true)
public @interface ConditionalOnOpenFeignEnabled {
}