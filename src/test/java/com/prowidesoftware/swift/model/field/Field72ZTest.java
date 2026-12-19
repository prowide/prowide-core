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

class Field72ZTest {

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "72Z",
                "ABCD\nABCD\nABCD",
                "ABCD",
                "AB/CD\nABCD\nABCD",
                "AB/CD",
                "/ABC\nABCD\nABCD",
                "/ABC",
                "ABC/\nABCD\nABCD",
                "ABC/",
                "A//B\nABCD\nABCD",
                "A//B",
                "AB:CD\nABCD\nABCD",
                "AB:CD",
                "A/B/C/D/E\nABCD\nABCD",
                "A/B/C/D/E",
                "ABCD\nAB/CD\nABCD",
                "ABCD\n/ABC\nABCD",
                "ABCD\nABC/\nABCD",
                "ABCD\nA//B\nABCD",
                "ABCD\nAB:CD\nABCD",
                "ABCD\nA/B/C/D/E\nABCD",
                "ABCD\nABCD\nAB/CD",
                "ABCD\nABCD\n/ABC",
                "ABCD\nABCD\nABC/",
                "ABCD\nABCD\nA//B",
                "ABCD\nABCD\nAB:CD",
                "ABCD\nABCD\nA/B/C/D/E");
    }
}
