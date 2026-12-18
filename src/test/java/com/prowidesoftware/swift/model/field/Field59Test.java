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

import com.prowidesoftware.swift.io.writer.FINWriterVisitor;
import org.junit.jupiter.api.Test;

public class Field59Test extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("59", "/acc\nbbb\nccc\nddd\neee");
    }

    @Test
    public void testGetValue() {
        final Field59 f = new Field59("/acc");
        assertEquals("/acc", f.getValue());
        f.setComponent2("c2");
        assertEquals("/acc\r\nc2", f.getValue());
    }

    @Test
    public void testGetValue2() {
        final Field59 f = new Field59("/acc\nbbb\nccc\nddd\neee");
        assertEquals("acc", f.getComponent1());
        assertEquals("bbb", f.getComponent2());
        assertEquals("ccc", f.getComponent3());
        assertEquals("ddd", f.getComponent4());
        assertEquals("eee", f.getComponent5());
    }

    @Test
    public void testGetValue3() {
        final Field59 f = new Field59("bbb\nccc\nddd\neee");
        assertNull(f.getComponent1());
        assertEquals("bbb", f.getComponent2());
        assertEquals("ccc", f.getComponent3());
        assertEquals("ddd", f.getComponent4());
        assertEquals("eee", f.getComponent5());
    }

    @Test
    public void testGetWithLabelsRepetitions() {
        final Field59 f = new Field59("/1234\nccc\nddd\neee\nfff");
        assertEquals("1234", f.getAccount());
        assertEquals("ccc", f.getNameAndAddressLine1());
        assertEquals("ddd", f.getNameAndAddressLine2());
        assertEquals("eee", f.getNameAndAddressLine3());
        assertEquals("fff", f.getNameAndAddressLine4());
        assertEquals(
                "ccc" + FINWriterVisitor.SWIFT_EOL + "ddd" + FINWriterVisitor.SWIFT_EOL + "eee"
                        + FINWriterVisitor.SWIFT_EOL + "fff",
                f.getNameAndAddress(FINWriterVisitor.SWIFT_EOL));
        assertEquals("ccc ddd eee fff", f.getNameAndAddress(" "));
        assertEquals("cccdddeeefff", f.getNameAndAddress());
        f.setComponent3(null);
        assertEquals("ccc eee fff", f.getNameAndAddress(" "));
    }

    @Test
    public void testSetWithLabelsRepetitions() {
        Field59 f = new Field59();
        f.setAccount("1234");
        assertEquals("1234", f.getComponent1());

        f.setNameAndAddressLine1("aaaa");
        assertEquals("aaaa", f.getComponent2());

        f.setNameAndAddressLine2("bbbb");
        assertEquals("bbbb", f.getComponent3());

        f.setNameAndAddressLine3("cccc");
        assertEquals("cccc", f.getComponent4());

        f.setNameAndAddressLine4("dddd");
        assertEquals("dddd", f.getComponent5());

        f = new Field59();
        f.setNameAndAddress("aaaa\nbbbb\ncccc");
        assertEquals(
                "aaaa" + FINWriterVisitor.SWIFT_EOL + "bbbb" + FINWriterVisitor.SWIFT_EOL + "cccc",
                f.getNameAndAddress(FINWriterVisitor.SWIFT_EOL));
        assertEquals("aaaa bbbb cccc", f.getNameAndAddress(" "));
        assertEquals("aaaabbbbcccc", f.getNameAndAddress());
    }

    @Test
    public void testMultilineApiGetLine1Empty() {
        assertNull(new Field59("").getLine(1));
    }

    @Test
    public void testMultilineApiGetLine1Null() {
        assertNull(new Field59((String) null).getLine(1));
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "59",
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
