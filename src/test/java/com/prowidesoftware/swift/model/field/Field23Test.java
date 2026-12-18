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

import com.prowidesoftware.swift.model.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class Field23Test extends AbstractFieldTest {

    @Override
    @Test
    public void testSerialization() {
        testSerializationImpl("23", "abcd/efgh/ijk/USD//aaa");
    }

    @Test
    public void testParse23() {
        Field23 f;

        f = new Field23((String) null);
        assertNull(f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());

        f = new Field23("");
        assertNull(f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());

        f = new Field23("abcd");
        assertEquals("abcd", f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());

        // a trailing slash is kept in the last component (GH-361)
        f = new Field23("abcd/");
        assertEquals("abcd/", f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertEquals("abcd/", f.getValue());

        f = new Field23("abcd/efgh");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());

        f = new Field23("abcd/efgh/");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh/", f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertEquals("abcd/efgh/", f.getValue());

        f = new Field23("abcd/efgh/ijk");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijk", f.getComponent3());
        assertNull(f.getComponent4());

        f = new Field23("abcd/efgh/ijk/");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijk/", f.getComponent3());
        assertNull(f.getComponent4());
        assertNull(f.getComponent4AsCurrency());
        assertEquals("abcd/efgh/ijk/", f.getValue());

        f = new Field23("abcd/efgh/ijk/USD");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijk", f.getComponent3());
        assertEquals("USD", f.getComponent4());

        f = new Field23("abcd/efgh/ijk/USD/");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijk", f.getComponent3());
        assertEquals("USD/", f.getComponent4());

        f = new Field23("abcd/efgh/ijk/USD//");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijk", f.getComponent3());
        assertEquals("USD//", f.getComponent4());

        f = new Field23("abcd/efgh/ijk/USD//aaa");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijk", f.getComponent3());
        assertEquals("USD//aaa", f.getComponent4());
    }

    @Test
    public void testParse23_WithMissingParts() {
        Field23 f;

        f = new Field23("abcd/efgh/ijkl/mnop");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijkl", f.getComponent3());
        assertEquals("mnop", f.getComponent4());
        assertEquals("abcd/efgh/ijkl/mnop", f.getValue());

        f = new Field23("/efgh/ijkl/mnop");
        assertNull(f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijkl", f.getComponent3());
        assertEquals("mnop", f.getComponent4());
        assertEquals("/efgh/ijkl/mnop", f.getValue());

        f = new Field23("abcd//ijkl/mnop");
        assertEquals("abcd", f.getComponent1());
        assertNull(f.getComponent2());
        assertEquals("ijkl", f.getComponent3());
        assertEquals("mnop", f.getComponent4());
        assertEquals("abcd//ijkl/mnop", f.getValue());

        f = new Field23("abcd/efgh//mnop");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertNull(f.getComponent3());
        assertEquals("mnop", f.getComponent4());
        assertEquals("abcd/efgh//mnop", f.getValue());

        f = new Field23("abcd///mnop");
        assertEquals("abcd", f.getComponent1());
        assertNull(f.getComponent2());
        assertNull(f.getComponent3());
        assertEquals("mnop", f.getComponent4());
        assertEquals("abcd///mnop", f.getValue());

        f = new Field23("abcd/efgh/ijkl/");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijkl/", f.getComponent3());
        assertNull(f.getComponent4());
        assertEquals("abcd/efgh/ijkl/", f.getValue());

        f = new Field23("abcd/efgh/ijkl");
        assertEquals("abcd", f.getComponent1());
        assertEquals("efgh", f.getComponent2());
        assertEquals("ijkl", f.getComponent3());
        assertNull(f.getComponent4());
        assertEquals("abcd/efgh/ijkl", f.getValue());
    }

    /*
     * GH-361: in most MTs (516, 526, 581, 604, 605, 700, 707, 708, 710, 752, 759, 760, 765, 767, 801, 935) field 23
     * is a plain 16x reference, while in MT305 and MT601 it is the structured 4!a/4!a/1!a/3!a option indicator.
     * Whatever the component split, serializing a parsed value must return the original value.
     */

    @ParameterizedTest
    @ValueSource(strings = {"LC26-BRN/00001", "GT81-BRN/00999", "A/B", "BUY/CALL", "/A/B"})
    void testRoundTrip_referenceWithSingleSlash(String value) {
        assertEquals(value, new Field23(value).getValue());
    }

    @ParameterizedTest
    @ValueSource(strings = {"LC26BRN00001", "A/B/C", "A/B/C/D", "A/B/C/D/E", "A//B", "A///B", "BUY/CALL/A/USD"})
    void testRoundTrip_referenceWithoutOrWithSeveralSlashes(String value) {
        assertEquals(value, new Field23(value).getValue());
    }

    @ParameterizedTest
    @ValueSource(strings = {"/A", "A/", "A/B/", "A/B/C/", "//A"})
    void testRoundTrip_referenceWithLeadingOrTrailingSlash(String value) {
        assertEquals(value, new Field23(value).getValue());
    }

    @Test
    void testRoundTrip_issueSample() {
        Field23 f = new Field23("LC26-BRN/00001");
        // component split as for the MT305 structure is kept
        assertEquals("LC26-BRN", f.getComponent1());
        assertEquals("00001", f.getComponent2());
        assertNull(f.getComponent3());
        assertNull(f.getComponent4());
        assertEquals("LC26-BRN/00001", f.getValue());
        assertEquals("LC26-BRN/00001", f.asTag().getValue());
        assertEquals("LC26-BRN/00001", new Field23(new Tag("23", "LC26-BRN/00001")).getValue());
    }

    @ParameterizedTest
    @ValueSource(strings = {"LC26-BRN/00001", "A/B/C", "BUY/CALL/A/USD", "A/", "/A", "A/B/C/"})
    void testRoundTrip_json(String value) {
        assertEquals(value, Field23.fromJson(new Field23(value).toJson()).getValue());
    }

    @Test
    void testSerialization_referenceValues() {
        testSerializationImpl("23", "LC26-BRN/00001", "GT81-BRN/00999", "A/B/C", "BUY/CALL/A/USD");
    }

    @Test
    void testBuildFromComponents_optionIndicator() {
        // MT305 / MT601 usage, must not change
        Field23 f = new Field23()
                .setComponent1("BUY")
                .setComponent2("CALL")
                .setComponent3("A")
                .setComponent4("USD");
        assertEquals("BUY/CALL/A/USD", f.getValue());
        assertEquals("USD", f.getCurrency());

        assertEquals("A//C", new Field23().setComponent1("A").setComponent3("C").getValue());
        assertEquals(
                "A///D", new Field23().setComponent1("A").setComponent4("D").getValue());
        assertEquals("A", new Field23().setComponent1("A").getValue());
    }

    @Test
    void testBuildFromComponents_twoComponents() {
        // GH-361: same value as Field23("A/B"), so the same serialization is expected
        assertEquals("A/B", new Field23().setComponent1("A").setComponent2("B").getValue());
    }

    @Test
    void testBuildFromComponents_emptyComponents() {
        // an empty component is treated as absent, as the String constructor does
        assertEquals("A", new Field23().setComponent1("A").setComponent2("").getValue());
        assertEquals(
                "A//C",
                new Field23()
                        .setComponent1("A")
                        .setComponent2("")
                        .setComponent3("C")
                        .getValue());
        assertEquals("", new Field23().setComponent1("").getValue());
    }

    @Test
    void testRoundTrip() {
        FieldRoundTripAssert.assertRoundTrip(
                "23", "LC26-BRN/00001", "BUY/CALL/A/USD", "SELL/PUT/E/EUR", "A/B/C/D/E", "A//B", "/A");
    }

    @Test
    void testGetValueDisplay() {
        // the display keeps the separators, so an MT7xx reference shows as it is written
        assertEquals("LC26-BRN/00001", new Field23("LC26-BRN/00001").getValueDisplay());
        assertEquals("BUY/CALL/A/USD", new Field23("BUY/CALL/A/USD").getValueDisplay());
        assertEquals("CALL", new Field23("BUY/CALL/A/USD").getValueDisplay(2, null));
    }
}
