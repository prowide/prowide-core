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

import org.junit.jupiter.api.Test;

public class Field94GTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("94G", ":PACO//Settled\nFully paid 49896.00 USD", ":SUBB//TYPE OF SAFEKEEPING/GS");
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "94G",
                ":AB12//ABCD\nABCD",
                ":AB12//ABCD",
                ":AB12//AB/CD\nABCD",
                ":AB12//AB/CD",
                ":AB12///ABC\nABCD",
                ":AB12///ABC",
                ":AB12//ABC/\nABCD",
                ":AB12//ABC/",
                ":AB12//A//B\nABCD",
                ":AB12//A//B",
                ":AB12//AB:CD\nABCD",
                ":AB12//AB:CD",
                ":AB12//A/B/C/D/E\nABCD",
                ":AB12//A/B/C/D/E",
                ":AB12//ABCD\nAB/CD",
                ":AB12//ABCD\n/ABC",
                ":AB12//ABCD\nABC/",
                ":AB12//ABCD\nA//B",
                ":AB12//ABCD\nAB:CD",
                ":AB12//ABCD\nA/B/C/D/E");
    }
}
