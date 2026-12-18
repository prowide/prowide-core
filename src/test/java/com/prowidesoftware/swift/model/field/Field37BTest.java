/*
 * Copyright 2006 Prowide
 * SPDX-License-Identifier: Apache-2.0
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.prowidesoftware.swift.model.field;

import org.junit.jupiter.api.Test;

class Field37BTest {

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "37B",
                "1234,5//260131D123/ABCD",
                "1234,5",
                "1234,5//260131D123/AB/CD",
                "1234,5//260131D123//ABC",
                "1234,5//260131D123/ABC/",
                "1234,5//260131D123/A//B",
                "1234,5//260131D123/AB:CD",
                "1234,5//260131D123/A/B/C/D/E");
    }
}
