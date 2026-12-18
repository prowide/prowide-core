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

class Field56BTest {

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "56B",
                "/D/ABCD\nABCD",
                "/D/AB/CD\nABCD",
                "/D//ABC\nABCD",
                "/D/ABC/\nABCD",
                "/D/A//B\nABCD",
                "/D/AB:CD\nABCD",
                "/D/A/B/C/D/E\nABCD",
                "/D/ABCD\nAB/CD",
                "/D/ABCD\n/ABC",
                "/D/ABCD\nABC/",
                "/D/ABCD\nA//B",
                "/D/ABCD\nAB:CD",
                "/D/ABCD\nA/B/C/D/E");
    }
}
