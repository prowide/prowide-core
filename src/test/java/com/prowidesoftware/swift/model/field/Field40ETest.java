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

class Field40ETest {

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "40E",
                "ABCD/ABCD",
                "ABCD",
                "AB/CD/ABCD",
                "AB/CD",
                "/ABC/ABCD",
                "/ABC",
                "ABC//ABCD",
                "A//B/ABCD",
                "A//B",
                "AB:CD/ABCD",
                "AB:CD",
                "A/B/C/D/E/ABCD",
                "A/B/C/D/E",
                "ABCD/AB/CD",
                "ABCD//ABC",
                "ABCD/ABC/",
                "ABCD/A//B",
                "ABCD/AB:CD",
                "ABCD/A/B/C/D/E");
    }
}
