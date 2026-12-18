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

import org.junit.jupiter.api.Test;

public class Field50HTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("50H", "/0000001111000000\r\nBNPPARIBAS\r\n66 VICTOIRE\r\nPARIS");
    }

    @Test
    public void testGetValue() {
        Field50H f = new Field50H("/0000001111000000\r\nBNPPARIBAS\r\n66 VICTOIRE\r\nPARIS\r\n");
        assertEquals(f.getComponent1(), "0000001111000000");
        assertEquals(f.getComponent2(), "BNPPARIBAS");
        assertEquals(f.getComponent3(), "66 VICTOIRE");
        assertEquals(f.getComponent4(), "PARIS");
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "50H",
                "/ABCD\nABCD\nABCD\nABCD",
                "/ABCD\nABCD",
                "/AB/CD\nABCD\nABCD\nABCD",
                "/AB/CD\nABCD",
                "//ABC\nABCD\nABCD\nABCD",
                "//ABC\nABCD",
                "/ABC/\nABCD\nABCD\nABCD",
                "/ABC/\nABCD",
                "/A//B\nABCD\nABCD\nABCD",
                "/A//B\nABCD",
                "/AB:CD\nABCD\nABCD\nABCD",
                "/AB:CD\nABCD",
                "/A/B/C/D/E\nABCD\nABCD\nABCD",
                "/A/B/C/D/E\nABCD",
                "/ABCD\nAB/CD\nABCD\nABCD",
                "/ABCD\nAB/CD",
                "/ABCD\n/ABC\nABCD\nABCD",
                "/ABCD\n/ABC",
                "/ABCD\nABC/\nABCD\nABCD",
                "/ABCD\nABC/",
                "/ABCD\nA//B\nABCD\nABCD",
                "/ABCD\nA//B",
                "/ABCD\nAB:CD\nABCD\nABCD",
                "/ABCD\nAB:CD",
                "/ABCD\nA/B/C/D/E\nABCD\nABCD",
                "/ABCD\nA/B/C/D/E",
                "/ABCD\nABCD\nAB/CD\nABCD",
                "/ABCD\nABCD\n/ABC\nABCD",
                "/ABCD\nABCD\nABC/\nABCD",
                "/ABCD\nABCD\nA//B\nABCD",
                "/ABCD\nABCD\nAB:CD\nABCD",
                "/ABCD\nABCD\nA/B/C/D/E\nABCD",
                "/ABCD\nABCD\nABCD\nAB/CD",
                "/ABCD\nABCD\nABCD\n/ABC",
                "/ABCD\nABCD\nABCD\nABC/",
                "/ABCD\nABCD\nABCD\nA//B",
                "/ABCD\nABCD\nABCD\nAB:CD",
                "/ABCD\nABCD\nABCD\nA/B/C/D/E");
    }
}
