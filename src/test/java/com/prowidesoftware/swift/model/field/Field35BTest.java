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
import org.apache.commons.lang3.Strings;
import org.junit.jupiter.api.Test;

public class Field35BTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("35B", "ISIN HELLO\nAAAA\nBBBB\nCCCC", "AAAA\nBBBB\nCCCC\nDDDD");
    }

    @Test
    public void testParse() {
        Field35B f = new Field35B();

        // remaining lines are ignored by parser
        f = new Field35B("ISIN HELLO\nAAAA\nBBBB\nCCCC\nDDDD\nEEEE\nFFFF\nGGGG");
        assertEquals("ISIN", f.getComponent1());
        assertEquals("HELLO", f.getComponent2());
        assertEquals("AAAA", f.getComponent3());
        assertEquals("BBBB", f.getComponent4());
        assertEquals("CCCC", f.getComponent5());
        assertEquals("DDDD", f.getComponent6());

        f = new Field35B("ISIN HELLO\nAAAA\nBBBB\nCCCC");
        assertEquals("ISIN", f.getComponent1());
        assertEquals("HELLO", f.getComponent2());
        assertEquals("AAAA", f.getComponent3());
        assertEquals("BBBB", f.getComponent4());
        assertEquals("CCCC", f.getComponent5());
        assertNull(f.getComponent6());

        f = new Field35B("ISIN HELLO");
        assertEquals("ISIN", f.getComponent1());
        assertEquals("HELLO", f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent5());
        assertNull(f.getComponent6());

        f = new Field35B("ISINHELLO");
        assertNull(f.getComponent1());
        assertNull(f.getComponent2());
        assertEquals("ISINHELLO", f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent5());
        assertNull(f.getComponent6());

        f = new Field35B(" ISINHELLO");
        assertNull(f.getComponent1());
        assertNull(f.getComponent2());
        assertEquals(" ISINHELLO", f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent5());
        assertNull(f.getComponent6());
    }

    @Test
    public void testGetValue() {
        Field35B f = new Field35B();
        String v = "ISIN HELLO\nAAAA\nBBBB\nCCCC\nDDDD";
        f = new Field35B(v);
        assertEquals(Strings.CS.replace(v, "\n", FINWriterVisitor.SWIFT_EOL), f.getValue());
    }

    @Test
    public void testGetValue_2() {
        Field35B f = new Field35B();
        String v = "ISIN 123456789012\nAAAA\nBBBB\nCCCC\nDDDD";
        f = new Field35B(v);
        assertEquals(Strings.CS.replace(v, "\n", FINWriterVisitor.SWIFT_EOL), f.getValue());
    }

    @Test
    public void testGetValue_3() {
        Field35B f = new Field35B();
        String v = "AAAA\nBBBB\nCCCC\nDDDD";
        f = new Field35B(v);
        assertEquals(Strings.CS.replace(v, "\n", FINWriterVisitor.SWIFT_EOL), f.getValue());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "35B",
                "ISIN AB12CD34EFAB\nABCD\nABCD\nABCD",
                "ISIN AB12CD34EFAB\nAB/CD\nABCD\nABCD",
                "ISIN AB12CD34EFAB\n/ABC\nABCD\nABCD",
                "ISIN AB12CD34EFAB\nABC/\nABCD\nABCD",
                "ISIN AB12CD34EFAB\nA//B\nABCD\nABCD",
                "ISIN AB12CD34EFAB\nAB:CD\nABCD\nABCD",
                "ISIN AB12CD34EFAB\nA/B/C/D/E\nABCD\nABCD",
                "ISIN AB12CD34EFAB\nABCD\nAB/CD\nABCD",
                "ISIN AB12CD34EFAB\nABCD\n/ABC\nABCD",
                "ISIN AB12CD34EFAB\nABCD\nABC/\nABCD",
                "ISIN AB12CD34EFAB\nABCD\nA//B\nABCD",
                "ISIN AB12CD34EFAB\nABCD\nAB:CD\nABCD",
                "ISIN AB12CD34EFAB\nABCD\nA/B/C/D/E\nABCD",
                "ISIN AB12CD34EFAB\nABCD\nABCD\nAB/CD",
                "ISIN AB12CD34EFAB\nABCD\nABCD\n/ABC",
                "ISIN AB12CD34EFAB\nABCD\nABCD\nABC/",
                "ISIN AB12CD34EFAB\nABCD\nABCD\nA//B",
                "ISIN AB12CD34EFAB\nABCD\nABCD\nAB:CD",
                "ISIN AB12CD34EFAB\nABCD\nABCD\nA/B/C/D/E");
    }
}
