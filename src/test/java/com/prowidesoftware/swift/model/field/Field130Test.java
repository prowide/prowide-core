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

class Field130Test {

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "130",
                "/12/ABCD\n/12/ABCD",
                "/12/AB/CD\n/12/ABCD",
                "/12//ABC\n/12/ABCD",
                "/12/ABC/\n/12/ABCD",
                "/12/A//B\n/12/ABCD",
                "/12/AB:CD\n/12/ABCD",
                "/12/A/B/C/D/E\n/12/ABCD",
                "/12/ABCD\n/12/AB/CD",
                "/12/ABCD\n/12//ABC",
                "/12/ABCD\n/12/ABC/",
                "/12/ABCD\n/12/A//B",
                "/12/ABCD\n/12/AB:CD",
                "/12/ABCD\n/12/A/B/C/D/E");
    }
}
