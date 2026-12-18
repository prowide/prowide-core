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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

public class Field52DTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("52D", "//SC1111111\r\nXXX XX\r\n111 XXXXXXXXX XX XXXXXX", "/D/SC1111111");
    }

    @Test
    public void test52D_issue6() {
        Field52D f = new Field52D("//SC1111111\r\n" + "XXX XX\r\n" + "111 XXXXXXXXX XX XXXXXX");
        assertNull(f.getComponent1());
        assertEquals("/SC1111111", f.getComponent2());
        assertEquals("XXX XX", f.getComponent3());
        assertEquals("111 XXXXXXXXX XX XXXXXX", f.getComponent4());
    }

    @Test
    public void test52D_2() {
        Field52D f = new Field52D("/D/SC1111111\r\n");
        assertEquals("D", f.getComponent1());
        assertEquals("SC1111111", f.getComponent2());
    }

    @Test
    public void test52D_3() {
        Field52D f = new Field52D("/D2/SC1111111\r\n");
        assertNull(f.getComponent1());
        assertEquals("D2/SC1111111", f.getComponent2());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "52D",
                "/D/ABCD\nABCD\nABCD\nABCD",
                "ABCD",
                "/D/AB/CD\nABCD\nABCD\nABCD",
                "AB/CD",
                "/D//ABC\nABCD\nABCD\nABCD",
                "/ABC",
                "/D/ABC/\nABCD\nABCD\nABCD",
                "ABC/",
                "/D/A//B\nABCD\nABCD\nABCD",
                "A//B",
                "/D/AB:CD\nABCD\nABCD\nABCD",
                "AB:CD",
                "/D/A/B/C/D/E\nABCD\nABCD\nABCD",
                "A/B/C/D/E",
                "/D/ABCD\nAB/CD\nABCD\nABCD",
                "/D/ABCD\n/ABC\nABCD\nABCD",
                "/D/ABCD\nABC/\nABCD\nABCD",
                "/D/ABCD\nA//B\nABCD\nABCD",
                "/D/ABCD\nAB:CD\nABCD\nABCD",
                "/D/ABCD\nA/B/C/D/E\nABCD\nABCD",
                "/D/ABCD\nABCD\nAB/CD\nABCD",
                "/D/ABCD\nABCD\n/ABC\nABCD",
                "/D/ABCD\nABCD\nABC/\nABCD",
                "/D/ABCD\nABCD\nA//B\nABCD",
                "/D/ABCD\nABCD\nAB:CD\nABCD",
                "/D/ABCD\nABCD\nA/B/C/D/E\nABCD",
                "/D/ABCD\nABCD\nABCD\nAB/CD",
                "/D/ABCD\nABCD\nABCD\n/ABC",
                "/D/ABCD\nABCD\nABCD\nABC/",
                "/D/ABCD\nABCD\nABCD\nA//B",
                "/D/ABCD\nABCD\nABCD\nAB:CD",
                "/D/ABCD\nABCD\nABCD\nA/B/C/D/E");
    }
}
