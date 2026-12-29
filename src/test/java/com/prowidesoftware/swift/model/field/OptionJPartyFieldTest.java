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
import static org.junit.jupiter.api.Assertions.assertNull;

import com.prowidesoftware.swift.model.field.OptionJPartyField.Codeword;
import org.junit.jupiter.api.Test;

/**
 * Test for API in the party field option J classes.
 */
public class OptionJPartyFieldTest {

    @Test
    public void testGetValueByCodeword() {
        TestPartyField f = new TestPartyField("/ABIC/CHASUS33\n" + "/NAME/12345xxxxx12345xxxxx12345+++++1234\n"
                + "/ACCT/12345xxxxx12345xxxxx12345/NETS/\n"
                + "/ADD1/12345xxxxx12345xxxxx12345+++++1234\n"
                + "5/ADD2/12345xxxxx12345xxxxx12345+++++123");
        assertNull(f.getValueByCodeword(Codeword.SVBY));
        assertNull(f.getValueByCodeword(Codeword.NETS));
        assertNull(f.getValueByCodeword(Codeword.SSIS));
        assertNull(f.getValueByCodeword(Codeword.LEIC));
        assertEquals("CHASUS33", f.getValueByCodeword(Codeword.ABIC));
        assertEquals("12345xxxxx12345xxxxx12345+++++1234", f.getValueByCodeword(Codeword.NAME));
        assertEquals("12345xxxxx12345xxxxx12345", f.getValueByCodeword(Codeword.ACCT));
        assertEquals("12345xxxxx12345xxxxx12345+++++12345", f.getValueByCodeword(Codeword.ADD1));
        assertEquals("12345xxxxx12345xxxxx12345+++++123", f.getValueByCodeword(Codeword.ADD2));
    }

    @Test
    public void testGetValueByCodewordCTRY() {
        TestPartyField f = new TestPartyField("/ABIC/CHASUS33/NAME/CHASE HQ/CITY/NEW YORK/CTRY/US");
        assertEquals("CHASUS33", f.getValueByCodeword(Codeword.ABIC));
        assertEquals("CHASE HQ", f.getValueByCodeword(Codeword.NAME));
        assertEquals("NEW YORK", f.getValueByCodeword(Codeword.CITY));
        assertEquals("US", f.getValueByCodeword(Codeword.CTRY));
    }

    @Test
    public void testGetValueByCodewordBlankValue() {
        // a codeword with blank value must not shift the following codeword/value pairs
        TestPartyField f = new TestPartyField("/ABIC/CHASUS33\n/NAME/CHASE\n/CITY/\n/CTRY/US");
        assertEquals("CHASUS33", f.getValueByCodeword(Codeword.ABIC));
        assertEquals("CHASE", f.getValueByCodeword(Codeword.NAME));
        assertEquals("", f.getValueByCodeword(Codeword.CITY));
        assertEquals("US", f.getValueByCodeword(Codeword.CTRY));
    }

    @Test
    public void testGetValueByCodewordBlankValueSameLine() {
        TestPartyField f = new TestPartyField("/NAME/SOME BANK/CITY//CTRY/DE");
        assertEquals("SOME BANK", f.getValueByCodeword(Codeword.NAME));
        assertEquals("", f.getValueByCodeword(Codeword.CITY));
        assertEquals("DE", f.getValueByCodeword(Codeword.CTRY));
    }

    @Test
    public void testGetValueByCodewordBlankValueAtEnd() {
        TestPartyField f = new TestPartyField("/NAME/SOME BANK\n/CITY/");
        assertEquals("SOME BANK", f.getValueByCodeword(Codeword.NAME));
        assertEquals("", f.getValueByCodeword(Codeword.CITY));
        assertNull(f.getValueByCodeword(Codeword.CTRY));

        // an unterminated trailing codeword (no closing slash) has no value
        TestPartyField g = new TestPartyField("/NAME/SOME BANK\n/CITY");
        assertNull(g.getValueByCodeword(Codeword.CITY));
    }

    private static class TestPartyField extends OptionJPartyField {

        TestPartyField(String value) {
            super(value);
        }

        @Override
        public String validatorPattern() {
            return null;
        }

        @Override
        public String getName() {
            return null;
        }
    }
}
