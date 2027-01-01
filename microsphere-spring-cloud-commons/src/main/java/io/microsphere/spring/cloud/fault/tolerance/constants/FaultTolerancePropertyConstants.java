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

package io.microsphere.spring.cloud.fault.tolerance.constants;

import io.microsphere.annotation.ConfigurationProperty;

import static io.microsphere.annotation.ConfigurationProperty.APPLICATION_SOURCE;
import static io.microsphere.spring.cloud.commons.constants.CommonsPropertyConstants.MICROSPHERE_SPRING_CLOUD_PROPERTY_NAME_PREFIX;
import static java.util.concurrent.TimeUnit.MINUTES;

/**
 * Fault-Tolerance Property Constants
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public interface FaultTolerancePropertyConstants {

    /**
     * Property name prefix
     */
    String FAULT_TOLERANCE_PROPERTY_NAME_PREFIX = MICROSPHERE_SPRING_CLOUD_PROPERTY_NAME_PREFIX + "fault-tolerance.";

    /**
     * Load Balancer property name prefix
     */
    String LOAD_BALANCER_PROPERTY_PREFIX = FAULT_TOLERANCE_PROPERTY_NAME_PREFIX + "load-balancer.";

    /**
     * The property name of warm-up time
     */
    @ConfigurationProperty(
            type = long.class,
            defaultValue = "600000",
            source = APPLICATION_SOURCE
    )
    String WARMUP_TIME_PROPERTY_NAME = FAULT_TOLERANCE_PROPERTY_NAME_PREFIX + "warmup-time";

    /**
     * The property name of weight
     */
    @ConfigurationProperty(
            type = int.class,
            defaultValue = "100",
            source = APPLICATION_SOURCE
    )
    String WEIGHT_PROPERTY_NAME = FAULT_TOLERANCE_PROPERTY_NAME_PREFIX + "weight";

    /**
     * The default property value of warm-up time : 10 minutes
     */
    long DEFAULT_WARMUP_TIME_PROPERTY_VALUE = MINUTES.toMillis(10);

    /**
     * The default property value of weight : 100
     */
    int DEFAULT_WEIGHT_PROPERTY_VALUE = 100;
}