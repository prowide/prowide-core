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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests for Field50U introduced in SRU2026.
 * Pattern: 16z (single narrative, max 16 chars).
 */
public class Field50UTest {

    @Test
    public void testParse() {
        Field50U f = new Field50U("ACC1234567890");
        assertEquals("ACC1234567890", f.getComponent1());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip("50U", "ACC1234567890", "AB/CD", "A//B", "AB:CD", "A/B/C/D/E");
    }
}
