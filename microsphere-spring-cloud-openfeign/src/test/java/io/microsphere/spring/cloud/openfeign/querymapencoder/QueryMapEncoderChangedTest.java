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

package io.microsphere.spring.cloud.openfeign.querymapencoder;

import feign.QueryMapEncoder;
import io.microsphere.spring.cloud.openfeign.FeignComponentAssert;
import io.microsphere.spring.cloud.openfeign.autorefresh.BaseTest;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author <a href="mailto:maimengzzz@gmail.com">韩超</a>
 * @since 1.0
 */
@SpringBootTest(classes = QueryMapEncoderChangedTest.class)
@EnableAutoConfiguration
class QueryMapEncoderChangedTest extends BaseTest<QueryMapEncoder> {

    @Override
    protected Class<? extends QueryMapEncoder> beforeTestComponentClass() {
        return AQueryMapEncoder.class;
    }

    @Override
    protected FeignComponentAssert<QueryMapEncoder> loadFeignComponentAssert() {
        return new QueryMapEncoderComponentAssert();
    }

    @Override
    protected String afterTestComponentConfigKey() {
        return "spring.cloud.openfeign.client.config.my-client.query-map-encoder";
    }

    @Override
    protected Class<? extends QueryMapEncoder> afterTestComponent() {
        return BQueryMapEncoder.class;
    }
}