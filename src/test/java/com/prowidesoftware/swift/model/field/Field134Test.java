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

class Field134Test {

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "134",
                "AAAADEFFXXX\nABCD\nABCD",
                "AAAADEFFXXX\nAB/CD\nABCD",
                "AAAADEFFXXX\n/ABC\nABCD",
                "AAAADEFFXXX\nABC/\nABCD",
                "AAAADEFFXXX\nA//B\nABCD",
                "AAAADEFFXXX\nAB:CD\nABCD",
                "AAAADEFFXXX\nA/B/C/D/E\nABCD",
                "AAAADEFFXXX\nABCD\nAB/CD",
                "AAAADEFFXXX\nABCD\n/ABC",
                "AAAADEFFXXX\nABCD\nABC/",
                "AAAADEFFXXX\nABCD\nA//B",
                "AAAADEFFXXX\nABCD\nAB:CD",
                "AAAADEFFXXX\nABCD\nA/B/C/D/E");
    }
}
