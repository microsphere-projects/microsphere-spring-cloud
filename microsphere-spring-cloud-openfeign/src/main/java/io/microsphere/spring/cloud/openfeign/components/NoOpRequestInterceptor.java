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

package io.microsphere.spring.cloud.openfeign.components;

import feign.RequestInterceptor;
import feign.RequestTemplate;

/**
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class NoOpRequestInterceptor implements RequestInterceptor {

    /**
     * A no-operation {@link RequestInterceptor} that does nothing when applied.
     * Used as a placeholder to ensure at least one interceptor is registered.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * RequestInterceptor noOp = NoOpRequestInterceptor.INSTANCE;
     * noOp.apply(requestTemplate); // does nothing
     * }</pre>
     */
    public static final NoOpRequestInterceptor INSTANCE = new NoOpRequestInterceptor();

    /**
     * Applies this interceptor to the given {@link RequestTemplate}. This implementation
     * intentionally performs no operation.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * NoOpRequestInterceptor.INSTANCE.apply(requestTemplate);
     * }</pre>
     *
     * @param template the {@link RequestTemplate} (ignored)
     */
    @Override
    public void apply(RequestTemplate template) {
        // No-op
    }
}