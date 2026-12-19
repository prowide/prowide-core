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

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;

/**
 * :4!c//35x[CRLF35x]0 -5
 */
public class Field70DTest {

    @Test
    public void testParse() {
        Field70D f = new Field70D(":REAS//INVALID FIELD 95P..DEAG//ABCDDEFFCU\n" + "S\n" + "/SETT/EUR145123");

        // get components API
        assertEquals("REAS", f.getComponent1());
        assertEquals("REAS", f.getQualifier());
        assertEquals("INVALID FIELD 95P..DEAG//ABCDDEFFCU", f.getComponent2());
        assertEquals("S", f.getComponent3());
        assertEquals("/SETT/EUR145123", f.getComponent4());

        // get Lines API
        assertEquals(":REAS//INVALID FIELD 95P..DEAG//ABCDDEFFCU", f.getLine(1));
        assertEquals("S", f.getLine(2));
        assertEquals("/SETT/EUR145123", f.getLine(3));

        assertEquals("ABCDDEFFCU", StringUtils.substringAfter(f.getComponent2(), "//"));
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "70D",
                ":AB12//ABCD\nABCD\nABCD",
                ":AB12//ABCD",
                ":AB12//AB/CD\nABCD\nABCD",
                ":AB12//AB/CD",
                ":AB12///ABC\nABCD\nABCD",
                ":AB12///ABC",
                ":AB12//ABC/\nABCD\nABCD",
                ":AB12//ABC/",
                ":AB12//A//B\nABCD\nABCD",
                ":AB12//A//B",
                ":AB12//AB:CD\nABCD\nABCD",
                ":AB12//AB:CD",
                ":AB12//A/B/C/D/E\nABCD\nABCD",
                ":AB12//A/B/C/D/E",
                ":AB12//ABCD\nAB/CD\nABCD",
                ":AB12//ABCD\n/ABC\nABCD",
                ":AB12//ABCD\nABC/\nABCD",
                ":AB12//ABCD\nA//B\nABCD",
                ":AB12//ABCD\nAB:CD\nABCD",
                ":AB12//ABCD\nA/B/C/D/E\nABCD",
                ":AB12//ABCD\nABCD\nAB/CD",
                ":AB12//ABCD\nABCD\n/ABC",
                ":AB12//ABCD\nABCD\nABC/",
                ":AB12//ABCD\nABCD\nA//B",
                ":AB12//ABCD\nABCD\nAB:CD",
                ":AB12//ABCD\nABCD\nA/B/C/D/E");
    }
}
