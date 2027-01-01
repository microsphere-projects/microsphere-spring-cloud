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

package io.microsphere.spring.cloud.openfeign;

import feign.InvocationHandlerFactory.MethodHandler;
import feign.ResponseHandler;
import feign.Target;
import io.microsphere.logging.Logger;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Map;

import static feign.Util.checkNotNull;
import static io.microsphere.logging.LoggerFactory.getLogger;
import static io.microsphere.reflect.FieldUtils.getFieldValue;
import static java.lang.String.format;
import static java.lang.reflect.Proxy.getInvocationHandler;
import static org.springframework.util.Assert.isTrue;
import static org.springframework.util.ClassUtils.isPresent;

/**
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @since 1.0.0
 */
public class ObservableFeignInvocationHandler implements InvocationHandler {

    private static final Logger log = getLogger(ObservableFeignInvocationHandler.class);
    public static FeignComponentAssert<?> componentAssert;
    public static Class expectComponentClass;

    private final Target target;
    private final Map<Method, MethodHandler> dispatch;

    ObservableFeignInvocationHandler(Target target, Map<Method, MethodHandler> dispatch) {
        this.target = checkNotNull(target, "target");
        this.dispatch = checkNotNull(dispatch, "dispatch for %s", target);
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if ("equals".equals(method.getName())) {
            try {
                Object otherHandler =
                        args.length > 0 && args[0] != null ? getInvocationHandler(args[0]) : null;
                return equals(otherHandler);
            } catch (IllegalArgumentException e) {
                return false;
            }
        } else if ("hashCode".equals(method.getName())) {
            return hashCode();
        } else if ("toString".equals(method.getName())) {
            return toString();
        } else if (!dispatch.containsKey(method)) {
            throw new UnsupportedOperationException(
                    format("Method \"%s\" should not be called", method.getName()));
        }

        MethodHandler methodHandler = dispatch.get(method);
        Object methodHandlerConfiguration = loadMethodHandlerConfiguration(methodHandler);
        ResponseHandler responseHandler = loadResponseHandler(methodHandler);
        isTrue(componentAssert.expect(methodHandlerConfiguration, responseHandler, expectComponentClass), "unexpected component");
        log.info("component validation is True");
        return dispatch.get(method).invoke(args);
    }

    protected Object loadMethodHandlerConfiguration(MethodHandler methodHandler) throws Exception {
        if (isPresent("feign.MethodHandlerConfiguration", ObservableFeignInvocationHandler.class.getClassLoader())) {
            return getFieldValue(true, methodHandler, "methodHandlerConfiguration");
        }
        return methodHandler;
    }

    protected ResponseHandler loadResponseHandler(MethodHandler methodHandler) throws Exception {
        return getFieldValue(true, methodHandler, "responseHandler");
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ObservableFeignInvocationHandler) {
            ObservableFeignInvocationHandler other = (ObservableFeignInvocationHandler) obj;
            return target.equals(other.target);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return target.hashCode();
    }

    @Override
    public String toString() {
        return target.toString();
    }
}