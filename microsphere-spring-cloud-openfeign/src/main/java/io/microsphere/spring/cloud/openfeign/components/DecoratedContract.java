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

import feign.Contract;
import feign.MethodMetadata;
import org.springframework.cloud.context.named.NamedContextFactory;
import org.springframework.cloud.openfeign.FeignClientProperties;
import org.springframework.cloud.openfeign.FeignClientProperties.FeignClientConfiguration;
import org.springframework.cloud.openfeign.FeignClientSpecification;

import java.util.List;

/**
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class DecoratedContract extends DecoratedFeignComponent<Contract> implements Contract {

    /**
     * Constructs a {@link DecoratedContract} wrapping the given {@link Contract} delegate.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * DecoratedContract contract = new DecoratedContract(
     *     "my-client", contextFactory, clientProperties, new Contract.Default());
     * }</pre>
     *
     * @param contextId        the Feign client context ID
     * @param contextFactory   the {@link NamedContextFactory} for resolving per-client contexts
     * @param clientProperties the {@link FeignClientProperties} for configuration lookup
     * @param delegate         the original {@link Contract} to delegate to
     */
    public DecoratedContract(String contextId, NamedContextFactory<FeignClientSpecification> contextFactory, FeignClientProperties clientProperties, Contract delegate) {
        super(contextId, contextFactory, clientProperties, delegate);
    }

    /**
     * Returns the configured {@link Contract} class from {@link FeignClientConfiguration},
     * falling back to {@link Contract} if not configured.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * Class<? extends Contract> type = decoratedContract.componentType();
     * }</pre>
     *
     * @return the {@link Contract} component type class
     */
    @Override
    protected Class<? extends Contract> componentType() {
        Class<Contract> contractClass = get(FeignClientConfiguration::getContract);
        return contractClass == null ? Contract.class : contractClass;
    }

    /**
     * Parses and validates metadata for the given target type by delegating to the
     * underlying {@link Contract}.
     *
     * <h4>Example Usage</h4>
     * <pre>{@code
     * List<MethodMetadata> metadata = decoratedContract.parseAndValidateMetadata(MyFeignClient.class);
     * }</pre>
     *
     * @param targetType the Feign client interface class to parse
     * @return the list of parsed {@link MethodMetadata}
     */
    @Override
    public List<MethodMetadata> parseAndValidateMetadata(Class<?> targetType) {
        return delegate().parseAndValidateMetadata(targetType);
    }
}