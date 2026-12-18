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

public class Field92JTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("92J", ":DDDD/EEEEEEEE/FFFF/EUR1234,56/AAAA");
    }

    /**
     * ':'4!c'/'[8c]'/'4!c'/'<CUR><AMOUNT>15['/'4!c]
     */
    @Test
    public void testField92JString() {
        Field92J f;

        f = new Field92J("");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":/");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J("://");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":///");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":////");
        assertTrue(StringUtils.isBlank(f.getComponent1()));
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD");
        assertEquals("DDDD", f.getComponent1());
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/");
        assertEquals("DDDD", f.getComponent1());
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE/");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertTrue(StringUtils.isBlank(f.getComponent3()));
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE/FFFF");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("FFFF", f.getComponent3());
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD//FFFF");
        assertEquals("DDDD", f.getComponent1());
        assertTrue(StringUtils.isBlank(f.getComponent2()));
        assertEquals("FFFF", f.getComponent3());
        assertTrue(StringUtils.isBlank(f.getComponent4()));
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE/FFFF/EUR");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("FFFF", f.getComponent3());
        assertEquals("EUR", f.getComponent4());
        assertTrue(StringUtils.isBlank(f.getComponent5()));
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE/FFFF/EUR1234");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("FFFF", f.getComponent3());
        assertEquals("EUR", f.getComponent4());
        assertEquals("1234", f.getComponent5());
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE/FFFF/EUR1234,");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("FFFF", f.getComponent3());
        assertEquals("EUR", f.getComponent4());
        assertEquals("1234,", f.getComponent5());
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE/FFFF/EUR1234,56");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("FFFF", f.getComponent3());
        assertEquals("EUR", f.getComponent4());
        assertEquals("1234,56", f.getComponent5());
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE/FFFF/EUR1234,56/");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("FFFF", f.getComponent3());
        assertEquals("EUR", f.getComponent4());
        assertEquals("1234,56", f.getComponent5());
        assertTrue(StringUtils.isBlank(f.getComponent6()));

        f = new Field92J(":DDDD/EEEEEEEE/FFFF/EUR1234,56/AAAA");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("EEEEEEEE", f.getComponent2());
        assertEquals("FFFF", f.getComponent3());
        assertEquals("EUR", f.getComponent4());
        assertEquals("1234,56", f.getComponent5());
        assertEquals("AAAA", f.getComponent6());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip("92J", ":AB12/AB1/AB12/USD1234,5/AB12", ":AB12//AB12/USD1234,5");
    }
}
