/*
 * Copyright 2006-2023 Prowide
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

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Field41DTest extends AbstractFieldTest {
    Field41D f = null;

    @BeforeEach
    public void setup() {
        f = null;
    }

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("41D", "ANY BANK\r\nBY NEGOTIATION", "A\r\nB\r\nC\r\nD\r\nE");
    }

    @Test
    public void testParse1() {
        f = new Field41D("ANY BANK\r\n" + "BY NEGOTIATION\n");
        assertNotNull(f.getComponent1());
        assertNotNull(f.getComponent5());
    }

    @Test
    public void testParse2() {
        f = new Field41D("A");
        assertEquals("A", f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent5());
    }

    @Test
    public void testParse3() {
        f = new Field41D("A\r\nB");
        assertEquals("A", f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertEquals("B", f.getComponent5());
    }

    @Test
    public void testParse4() {
        f = new Field41D("A\r\nB\r\nC");
        assertEquals("A", f.getComponent1());
        assertEquals("B", f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertEquals("C", f.getComponent5());
    }

    @Test
    public void testParse5() {
        f = new Field41D("A\r\nB\r\nC\r\nD");
        assertEquals("A", f.getComponent1());
        assertEquals("B", f.getComponent2());
        assertEquals("C", f.getComponent3());
        assertNull(f.getComponent4());
        assertEquals("D", f.getComponent5());
    }

    @Test
    public void testParse6() {
        f = new Field41D("A\r\nB\r\nC\r\nD\r\nE");
        assertEquals("A", f.getComponent1());
        assertEquals("B", f.getComponent2());
        assertEquals("C", f.getComponent3());
        assertEquals("D", f.getComponent4());
        assertEquals("E", f.getComponent5());
    }

    @Test
    public void testParse7() {
        f = new Field41D("A\r\nB\r\nC\r\nD\r\nE\r\nFOO");
        assertEquals("A", f.getComponent1());
        assertEquals("B", f.getComponent2());
        assertEquals("C", f.getComponent3());
        assertEquals("D", f.getComponent4());
        assertEquals("E", f.getComponent5());
    }

    @Test
    public void testName() {
        String s = "c1\nc5";
        Field41D f = new Field41D(s);
        assertFalse(StringUtils.isEmpty(f.getComponent5()));
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "41D",
                "ABCD\nABCD\nABCD\nABCD",
                "ABCD\nABCD",
                "AB/CD\nABCD\nABCD\nABCD",
                "AB/CD\nABCD",
                "/ABC\nABCD\nABCD\nABCD",
                "/ABC\nABCD",
                "ABC/\nABCD\nABCD\nABCD",
                "ABC/\nABCD",
                "A//B\nABCD\nABCD\nABCD",
                "A//B\nABCD",
                "AB:CD\nABCD\nABCD\nABCD",
                "AB:CD\nABCD",
                "A/B/C/D/E\nABCD\nABCD\nABCD",
                "A/B/C/D/E\nABCD",
                "ABCD\nAB/CD\nABCD\nABCD",
                "ABCD\nAB/CD",
                "ABCD\n/ABC\nABCD\nABCD",
                "ABCD\n/ABC",
                "ABCD\nABC/\nABCD\nABCD",
                "ABCD\nABC/",
                "ABCD\nA//B\nABCD\nABCD",
                "ABCD\nA//B",
                "ABCD\nAB:CD\nABCD\nABCD",
                "ABCD\nAB:CD",
                "ABCD\nA/B/C/D/E\nABCD\nABCD",
                "ABCD\nA/B/C/D/E",
                "ABCD\nABCD\nAB/CD\nABCD",
                "ABCD\nABCD\n/ABC\nABCD",
                "ABCD\nABCD\nABC/\nABCD",
                "ABCD\nABCD\nA//B\nABCD",
                "ABCD\nABCD\nAB:CD\nABCD",
                "ABCD\nABCD\nA/B/C/D/E\nABCD",
                "ABCD\nABCD\nABCD\nAB/CD",
                "ABCD\nABCD\nABCD\n/ABC",
                "ABCD\nABCD\nABCD\nABC/",
                "ABCD\nABCD\nABCD\nA//B",
                "ABCD\nABCD\nABCD\nAB:CD",
                "ABCD\nABCD\nABCD\nA/B/C/D/E");
    }
}
