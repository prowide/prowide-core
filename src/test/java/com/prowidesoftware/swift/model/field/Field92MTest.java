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
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;

public class Field92MTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("92M", ":DDDD//EEEEEEEE123/FFFF");
    }

    @Test
    public void testField92MString() {
        Field92M f;

        f = new Field92M("");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M(":");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M(":/");
        // assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M("://");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M(":///");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M(":DDDD");
        assertEquals("DDDD", f.getComponent1());
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M(":DDDD//");
        assertEquals("DDDD", f.getComponent1());
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M(":DDDD//EEEEEEEE");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M(":DDDD//EEEEEEEE123/");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("123", f.getComponent3());
        assertTrue(StringUtils.isBlank(f.getComponent4()));

        f = new Field92M(":DDDD//EEEEEEEE123/FFFF");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("123", f.getComponent3());
        assertEquals("FFFF", f.getComponent4());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip("92M", ":AB12//USD1234,5/1234,5");
    }
}
