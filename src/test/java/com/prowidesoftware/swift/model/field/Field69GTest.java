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
 * Tests for Field69G introduced in SRU2026 (MT 564).
 * SR2026 corrected syntax (Updates to the MFVR §2.4 / SRG §2.5.2 / XSD fin.564 F69G_Type):
 * :4!c//&lt;DATE4&gt;&lt;TIME2&gt;[,3n][/[N]&lt;TIME3&gt;]//&lt;DATE4&gt;&lt;TIME2&gt;[,3n][/[N]&lt;TIME3&gt;]
 * i.e. the two date/time blocks are separated by "//" and the fractional seconds use a "," prefix.
 */
public class Field69GTest {

    @Test
    public void testParse_simple() {
        Field69G f = new Field69G(":TRDP//20260101120000//20260102120000");
        assertEquals("TRDP", f.getComponent1());
        assertEquals("20260101", f.getComponent2());
        assertEquals("120000", f.getComponent3());
        assertEquals("20260102", f.getComponent7());
        assertEquals("120000", f.getComponent8());
    }

    @Test
    public void testParse_withDecimals() {
        Field69G f = new Field69G(":TRDP//20260101120000,500//20260102120000,250");
        assertEquals("TRDP", f.getComponent1());
        assertEquals("500", f.getComponent4());
        assertEquals("250", f.getComponent9());
    }

    @Test
    public void testParse_withOffsets() {
        Field69G f = new Field69G(":SETT//20260415143000,123/0600//20260416143000,456/N0700");
        // block 1: date/time/decimals + positive offset (no sign)
        assertEquals("20260415", f.getComponent2());
        assertEquals("143000", f.getComponent3());
        assertEquals("123", f.getComponent4());
        assertNull(f.getComponent5());
        assertEquals("0600", f.getComponent6());
        // block 2: date/time/decimals + negative offset (sign N)
        assertEquals("20260416", f.getComponent7());
        assertEquals("143000", f.getComponent8());
        assertEquals("456", f.getComponent9());
        assertEquals("N", f.getComponent10());
        assertEquals("0700", f.getComponent11());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "69G",
                ":TRDP//20260101120000//20260102120000",
                ":TRDP//20260101120000,500//20260102120000,250",
                ":TRDP//20260101120000,500/N1230//20260102120000,250/N0100",
                ":TRDP//20260101120000/0200//20260102120000/N0100");
    }
}
