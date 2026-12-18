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

public class Field98DTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("98D", "20150827121212/a10");
    }

    @Test
    public void testField98D() {
        Field98D f;

        f = new Field98D("");
        assertNull(f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent5());
        assertEquals("", f.getValue());

        f = new Field98D("20150827");
        assertEquals("20150827", f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent5());
        assertEquals("20150827", f.getValue());

        f = new Field98D("20150827121212");
        assertEquals("20150827", f.getComponent1());
        assertEquals("121212", f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent5());
        assertEquals("20150827121212", f.getValue());

        f = new Field98D("20150827121212,FOO");
        assertEquals("20150827", f.getComponent1());
        assertEquals("121212", f.getComponent2());
        assertEquals("FOO", f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent5());
        assertEquals("20150827121212,FOO", f.getValue());

        f = new Field98D("20150827121212,FOO/a");
        assertEquals("20150827", f.getComponent1());
        assertEquals("121212", f.getComponent2());
        assertEquals("FOO", f.getComponent3());
        assertEquals("a", f.getComponent4());
        assertNull(f.getComponent5());
        assertEquals("20150827121212,FOO/a", f.getValue());

        f = new Field98D("20150827121212,FOO/a");
        assertEquals("20150827", f.getComponent1());
        assertEquals("121212", f.getComponent2());
        assertEquals("FOO", f.getComponent3());
        assertEquals("a", f.getComponent4());
        assertNull(f.getComponent5());
        assertEquals("20150827121212,FOO/a", f.getValue());

        f = new Field98D("20150827121212,FOO/a1020");
        assertEquals("20150827", f.getComponent1());
        assertEquals("121212", f.getComponent2());
        assertEquals("FOO", f.getComponent3());
        assertEquals("a", f.getComponent4());
        assertEquals("1020", f.getComponent5());
        assertEquals("20150827121212,FOO/a1020", f.getValue());

        f = new Field98D("20150827121212,FOO/a10");
        assertEquals("20150827", f.getComponent1());
        assertEquals("121212", f.getComponent2());
        assertEquals("FOO", f.getComponent3());
        assertEquals("a", f.getComponent4());
        assertEquals("10", f.getComponent5());
        assertEquals("20150827121212,FOO/a10", f.getValue());

        f = new Field98D("20150827121212/a10");
        assertEquals("20150827", f.getComponent1());
        assertEquals("121212", f.getComponent2());
        assertNull(f.getComponent3());
        assertEquals("a", f.getComponent4());
        assertEquals("10", f.getComponent5());
        assertEquals("20150827121212/a10", f.getValue());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "98D", "20260131123045,123/12", "20260131123045,123/N0130", "20260131123045");
    }
}
