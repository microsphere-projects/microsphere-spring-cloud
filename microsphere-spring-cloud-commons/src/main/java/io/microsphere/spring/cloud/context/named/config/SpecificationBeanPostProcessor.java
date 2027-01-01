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

package io.microsphere.spring.cloud.context.named.config;

import io.microsphere.spring.beans.factory.config.GenericBeanPostProcessorAdapter;
import io.microsphere.spring.cloud.context.named.SpecificationCustomizer;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.cloud.context.named.NamedContextFactory.Specification;

import java.util.List;

import static io.microsphere.spring.beans.BeanUtils.getSortedBeans;

/**
 * {@link BeanPostProcessor} for {@link Specification}
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see SpecificationCustomizer
 * @since 0.0.1
 */
public class SpecificationBeanPostProcessor extends GenericBeanPostProcessorAdapter<Specification> implements BeanFactoryAware {

    private List<SpecificationCustomizer> customizers;

    @Override
    protected void processAfterInitialization(Specification bean, String beanName) throws BeansException {
        customizers.forEach(customizer -> customizer.customize(bean, beanName));
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.customizers = getSortedBeans(beanFactory, SpecificationCustomizer.class);
    }
}