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

package io.microsphere.spring.cloud.fault.tolerance.loadbalancer.util;

import static java.lang.Math.min;
import static java.lang.Math.pow;
import static java.lang.Math.round;


/**
 * The utilities class of Load Balancer
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public abstract class LoadBalancerUtils {

    /**
     * Calculate the weight according to the uptime proportion of the warmup time.
     * The new weight will be within 1 (inclusive) to weight (inclusive).
     *
     * @param uptime the uptime in milliseconds
     * @param warmup the warmup time in milliseconds
     * @param weight the weight of an invoker
     * @return weight which takes warmup into account
     */
    public static int calculateWarmupWeight(long uptime, long warmup, int weight) {
        int ww = (int) (round(pow((uptime / (double) warmup), 2) * weight));
        return ww < 1 ? 1 : (min(ww, weight));
    }

    private LoadBalancerUtils() {
    }
}