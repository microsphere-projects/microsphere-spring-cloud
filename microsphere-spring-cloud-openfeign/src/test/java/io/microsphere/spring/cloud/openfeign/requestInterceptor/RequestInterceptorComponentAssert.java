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

package io.microsphere.spring.cloud.openfeign.requestInterceptor;

import feign.RequestInterceptor;
import feign.ResponseHandler;
import io.microsphere.spring.cloud.openfeign.FeignComponentAssert;
import io.microsphere.spring.cloud.openfeign.components.CompositedRequestInterceptor;

import java.util.List;

import static io.microsphere.reflect.FieldUtils.getFieldValue;

/**
 * @author <a href="mailto:hanchao@66yunlian.com">韩超</a>
 * @since 1.0.0
 */
public class RequestInterceptorComponentAssert extends FeignComponentAssert<RequestInterceptor> {

    @Override
    protected CompositedRequestInterceptor loadCurrentComponent(Object configuration, ResponseHandler responseHandler) throws Exception {
        List<RequestInterceptor> retryer = getFieldValue(true, configuration, "requestInterceptors");
        for (RequestInterceptor interceptor : retryer) {
            if (interceptor instanceof CompositedRequestInterceptor) {
                return (CompositedRequestInterceptor) interceptor;
            }
        }
        return null;
    }

    @Override
    public boolean expect(Object configuration, ResponseHandler responseHandler, Class<RequestInterceptor> expectedClass) throws Exception {
        CompositedRequestInterceptor requestInterceptor = loadCurrentComponent(configuration, responseHandler);
        for (RequestInterceptor interceptor : requestInterceptor.getRequestInterceptors()) {
            if (expectedClass.equals(interceptor.getClass()))
                return true;
        }
        return false;
    }
}