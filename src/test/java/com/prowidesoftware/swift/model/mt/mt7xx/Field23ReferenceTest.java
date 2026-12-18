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
package com.prowidesoftware.swift.model.mt.mt7xx;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.prowidesoftware.swift.model.field.Field20;
import com.prowidesoftware.swift.model.field.Field23;
import com.prowidesoftware.swift.model.mt.AbstractMT;
import com.prowidesoftware.swift.model.mt.mt3xx.MT305;
import com.prowidesoftware.swift.model.mt.mt6xx.MT601;
import java.io.IOException;
import java.util.function.Function;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * GH-361: field 23 as a 16x reference (deal, undertaking or documentary credit number) in category 7 messages,
 * while the same {@link Field23} class models the structured option indicator of MT305 and MT601.
 */
class Field23ReferenceTest {

    private static final String REFERENCE = "LC26-BRN/00001";

    static Stream<Arguments> category7() {
        return Stream.of(
                Arguments.of("707", (Function<AbstractMT, Field23>) mt -> ((MT707) mt).getField23()),
                Arguments.of("708", (Function<AbstractMT, Field23>) mt -> ((MT708) mt).getField23()),
                Arguments.of("759", (Function<AbstractMT, Field23>) mt -> ((MT759) mt).getField23()),
                Arguments.of("760", (Function<AbstractMT, Field23>) mt -> ((MT760) mt).getField23()),
                Arguments.of("765", (Function<AbstractMT, Field23>) mt -> ((MT765) mt).getField23()),
                Arguments.of("767", (Function<AbstractMT, Field23>) mt -> ((MT767) mt).getField23()));
    }

    private static String fin(String mt, String field23) {
        return "{1:F01AAAADEM0AXXX0000000000}{2:I" + mt + "BBBBITRRXXXXN}{4:\n"
                + ":20:OURREF\n"
                + ":23:" + field23 + "\n"
                + "-}";
    }

    @ParameterizedTest(name = "MT{0}")
    @MethodSource("category7")
    void testParse(String mt, Function<AbstractMT, Field23> getter) throws IOException {
        AbstractMT parsed = AbstractMT.parse(fin(mt, REFERENCE));
        // the raw tag is not affected
        assertEquals(REFERENCE, parsed.getSwiftMessage().getBlock4().getTagValue("23"));
        // the typed accessor must return the same value
        assertEquals(REFERENCE, getter.apply(parsed).getValue());
    }

    @ParameterizedTest(name = "MT{0}")
    @MethodSource("category7")
    void testParseAndRewrite(String mt, Function<AbstractMT, Field23> getter) throws IOException {
        AbstractMT parsed = AbstractMT.parse(fin(mt, REFERENCE));
        AbstractMT copy = AbstractMT.parse(fin(mt, getter.apply(parsed).getValue()));
        assertEquals(REFERENCE, copy.getSwiftMessage().getBlock4().getTagValue("23"));
    }

    @Test
    void testBuildMT760() throws IOException {
        MT760 mt = new MT760("AAAADEM0XXX", "BBBBITRRXXX");
        mt.append(new Field20("OURREF"));
        mt.append(new Field23("GT81-BRN/00999"));

        // the value written to the FIN block 4 is the one given to the field
        assertEquals("GT81-BRN/00999", mt.getSwiftMessage().getBlock4().getTagValue("23"));
        assertEquals("GT81-BRN/00999", mt.getField23().getValue());

        MT760 reparsed = (MT760) AbstractMT.parse(mt.message());
        assertEquals("GT81-BRN/00999", reparsed.getField23().getValue());
    }

    @Test
    void testBuildMT759() {
        MT759 mt = new MT759("AAAADEM0XXX", "BBBBITRRXXX");
        mt.append(new Field20("OURREF"));
        mt.append(new Field23(REFERENCE));
        assertEquals(REFERENCE, mt.getSwiftMessage().getBlock4().getTagValue("23"));
    }

    @Test
    void testOptionIndicatorMT305() throws IOException {
        MT305 mt = (MT305) AbstractMT.parse(fin("305", "BUY/CALL/A/USD"));
        Field23 f = mt.getField23();
        assertEquals("BUY", f.getComponent1());
        assertEquals("CALL", f.getComponent2());
        assertEquals("A", f.getComponent3());
        assertEquals("USD", f.getComponent4());
        assertEquals("BUY/CALL/A/USD", f.getValue());
    }

    @Test
    void testOptionIndicatorMT601() throws IOException {
        MT601 mt = (MT601) AbstractMT.parse(fin("601", "SELL/PUT/E/EUR"));
        Field23 f = mt.getField23();
        assertEquals("SELL", f.getComponent1());
        assertEquals("PUT", f.getComponent2());
        assertEquals("E", f.getComponent3());
        assertEquals("EUR", f.getComponent4());
        assertEquals("SELL/PUT/E/EUR", f.getValue());
    }
}
