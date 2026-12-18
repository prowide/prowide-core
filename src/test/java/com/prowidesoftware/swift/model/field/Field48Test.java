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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Field48Test extends AbstractFieldTest {
    Field48 f = null;

    @BeforeEach
    public void setup() {
        f = null;
    }

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("48", "1", "1/FOO");
    }

    @Test
    public void testGetValue1() {
        f = new Field48();
        f.setComponent1("1234");
        assertEquals("1234", f.getValue());
    }

    @Test
    public void testGetValue2() {
        f = new Field48();
        f.setComponent1("1234");
        f.setComponent2("FOO");
        assertEquals("1234/FOO", f.getValue());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "48", "123/ABCD", "123", "123/AB/CD", "123//ABC", "123/ABC/", "123/A//B", "123/AB:CD", "123/A/B/C/D/E");
    }
}
