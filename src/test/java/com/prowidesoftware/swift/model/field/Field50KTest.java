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

import com.prowidesoftware.swift.io.writer.FINWriterVisitor;
import org.junit.jupiter.api.Test;

public class Field50KTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("50K", "/acc", "/acc\nbbb\nccc\nddd\neee");
    }

    @Test
    public void testSerialization2() {
        Field50K f = new Field50K("/345345234534\nSDFGSDFGSDFGSD");
        assertNotNull(f.getValue());
        assertEquals("/345345234534" + FINWriterVisitor.SWIFT_EOL + "SDFGSDFGSDFGSD", f.getValue());
    }

    @Test
    public void testGetValue() {
        Field50K f = new Field50K("/acc");
        assertEquals("/acc", f.getValue());
        f.setComponent2("c2");
        assertEquals("/acc\r\nc2", f.getValue());
    }

    @Test
    public void testGetValue2() {
        Field50K f = new Field50K("/acc\nbbb\nccc\nddd\neee");
        assertEquals("acc", f.getComponent1());
        assertEquals("bbb", f.getComponent2());
        assertEquals("ccc", f.getComponent3());
        assertEquals("ddd", f.getComponent4());
        assertEquals("eee", f.getComponent5());
    }

    @Test
    public void testGetValue3() {
        Field50K f = new Field50K("bbb\nccc\nddd\neee");
        assertNull(f.getComponent1());
        assertEquals("bbb", f.getComponent2());
        assertEquals("ccc", f.getComponent3());
        assertEquals("ddd", f.getComponent4());
        assertEquals("eee", f.getComponent5());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "50K",
                "/ABCD\nABCD\nABCD\nABCD",
                "ABCD",
                "/AB/CD\nABCD\nABCD\nABCD",
                "AB/CD",
                "//ABC\nABCD\nABCD\nABCD",
                "/ABC",
                "/ABC/\nABCD\nABCD\nABCD",
                "ABC/",
                "/A//B\nABCD\nABCD\nABCD",
                "A//B",
                "/AB:CD\nABCD\nABCD\nABCD",
                "AB:CD",
                "/A/B/C/D/E\nABCD\nABCD\nABCD",
                "A/B/C/D/E",
                "/ABCD\nAB/CD\nABCD\nABCD",
                "/ABCD\n/ABC\nABCD\nABCD",
                "/ABCD\nABC/\nABCD\nABCD",
                "/ABCD\nA//B\nABCD\nABCD",
                "/ABCD\nAB:CD\nABCD\nABCD",
                "/ABCD\nA/B/C/D/E\nABCD\nABCD",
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
