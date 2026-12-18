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

import org.junit.jupiter.api.Test;

public class Field93FTest {

    public void testParse() {
        Field93F f = new Field93F(":DDDD/111fffff/EEEE/N1234,");
        assertEquals("DDDD", f.getComponent1());
        assertEquals("111fffff", f.getComponent2());
        assertEquals("EEEE", f.getComponent3());
        assertEquals("N", f.getComponent4());
        assertEquals("1234,", f.getComponent5());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip("93F", ":AB12/AB1/AB12/N1234,5", ":AB12//AB12/1234,5");
        FieldRoundTripAssert.assertRoundTrip(
                "93F",
                ":DDDD//EEEE/1234,",
                ":DDDD//EEEE/N1234,",
                ":DDDD/111fffff/EEEE/1234,",
                ":DDDD/111fffff/EEEE/N1234,");
    }
}
