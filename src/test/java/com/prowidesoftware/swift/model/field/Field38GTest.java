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

import org.junit.jupiter.api.Test;

public class Field38GTest extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("38G", "11A/22b");
    }

    @Test
    public void test() {
        final Field38G f = new Field38G("11A/22b");
        assertEquals("11", f.getComponent1());
        assertEquals(11, f.getComponent1AsLong());
        assertEquals("A", f.getComponent2());
        assertEquals("22", f.getComponent3());
        assertEquals(22, f.getComponent3AsLong());
        assertEquals("b", f.getComponent4());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip("38G", "12A/12A");
    }
}
