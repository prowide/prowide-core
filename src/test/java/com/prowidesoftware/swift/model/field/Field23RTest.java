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

class Field23RTest {

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "23R",
                "AB12\nABCD\nABCD",
                "AB12",
                "AB12\nAB/CD\nABCD",
                "AB12\n/ABC\nABCD",
                "AB12\nABC/\nABCD",
                "AB12\nA//B\nABCD",
                "AB12\nAB:CD\nABCD",
                "AB12\nA/B/C/D/E\nABCD",
                "AB12\nABCD\nAB/CD",
                "AB12\nABCD\n/ABC",
                "AB12\nABCD\nABC/",
                "AB12\nABCD\nA//B",
                "AB12\nABCD\nAB:CD",
                "AB12\nABCD\nA/B/C/D/E");
    }
}
