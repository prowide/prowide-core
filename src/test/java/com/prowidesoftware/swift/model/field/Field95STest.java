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

class Field95STest {

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "95S",
                ":AB12/AB1/AB12/DE/ABCD",
                ":AB12//AB12/DE/ABCD",
                ":AB12/AB1/AB12/DE/AB/CD",
                ":AB12//AB12/DE/AB/CD",
                ":AB12/AB1/AB12/DE//ABC",
                ":AB12//AB12/DE//ABC",
                ":AB12/AB1/AB12/DE/ABC/",
                ":AB12//AB12/DE/ABC/",
                ":AB12/AB1/AB12/DE/A//B",
                ":AB12//AB12/DE/A//B",
                ":AB12/AB1/AB12/DE/AB:CD",
                ":AB12//AB12/DE/AB:CD",
                ":AB12/AB1/AB12/DE/A/B/C/D/E",
                ":AB12//AB12/DE/A/B/C/D/E");
    }
}
