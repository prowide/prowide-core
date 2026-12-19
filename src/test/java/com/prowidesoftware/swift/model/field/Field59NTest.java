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
 * Tests for Field59N introduced in SRU2026 (Beneficiary in MT 700/705/707/710/720/740/760/765/767/785).
 * Pattern: 35z[$35z]0-3 (up to 4 narrative lines).
 */
public class Field59NTest {

    @Test
    public void testParse_singleLine() {
        Field59N f = new Field59N("JANE DOE");
        assertEquals("JANE DOE", f.getComponent1());
        assertNull(f.getComponent2());
    }

    @Test
    public void testParse_multiLine() {
        Field59N f = new Field59N("JANE DOE\n123 MAIN STREET\nBRUSSELS\nBE");
        assertEquals("JANE DOE", f.getComponent1());
        assertEquals("123 MAIN STREET", f.getComponent2());
        assertEquals("BRUSSELS", f.getComponent3());
        assertEquals("BE", f.getComponent4());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "59N",
                "line1",
                "line1\nline2",
                "line1\nline2\nline3\nline4",
                "AB/CD",
                "A//B",
                "AB:CD",
                "A/B/C/D/E",
                "AB/CD\nA//B\nAB:CD\nA/B/C/D/E");
    }
}
