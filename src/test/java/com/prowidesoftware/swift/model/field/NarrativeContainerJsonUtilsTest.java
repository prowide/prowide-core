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

public class NarrativeContainerJsonUtilsTest {

    @Test
    void countNarrativesInJsonTestSimple() {
        String json = "{\n" + "'name': '70',\n"
                + "'narrative':  'VALUE 1 ',\n"
                + "'narrative2': 'VALUE 2 ',\n"
                + "'narrative3': 'VALUE 3 ',\n"
                + "'narrative4': 'VALUE 4 '\n"
                + "}";
        assertEquals(4, NarrativeContainerJsonUtils.countNarrativesInJson(json));
    }

    @Test
    void countNarrativesInJsonTestDouble() {
        String json = "{\n" + "\"name\": \"70\",\n"
                + "\"narrative\":  \"VALUE 1 \",\n"
                + "\"narrative2\": \"VALUE 2 \",\n"
                + "\"narrative3\": \"VALUE 3 \",\n"
                + "\"narrative4\": \"VALUE 4 \"\n"
                + "}";
        assertEquals(4, NarrativeContainerJsonUtils.countNarrativesInJson(json));
    }

    @Test
    void countNarrativesInJsonTestComplex() {
        String json = "{\"name\":\"71B\",\n" + "\"narrative\":  \"VALUE 1 \",\n"
                + "\"narrative2\": \"VALUE 2 \",\n"
                + "\"narrative3\": \"VALUE 3 \",\n"
                + "\"narrative4\": \"VALUE 4 \"\n"
                + "\"structured\":[{ \"narrativeFragments\":\n"
                + "[\"CAPITAL GAINS TAX RELATING TO\",\n"
                + "\"THE PERIOD 1998-07-01 2022-10-30\",\n"
                + "\"REF 009524780232\",\"BANCA DEL TEST\",\n"
                + "\"(REF. ART. 6 DL 461/97)\"],\n"
                + "\"narrativeSupplementFragments\":[],\n"
                + "\"codeword\":\"WITX\"\n"
                + "}],\n"
                + "\"unstructuredFragments\":[]}\n";
        assertEquals(4, NarrativeContainerJsonUtils.countNarrativesInJson(json));
    }
}
