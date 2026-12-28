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
package com.prowidesoftware.swift.model.mt.mt5xx;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class MT535Test {

    @Disabled("B1b1 and B1c cannot be uniquely identified in this context")
    @Test
    public void test1() {
        MT535 m = new MT535();
        m.append(MT535.SequenceB1b.newInstance(MT535.SequenceB1b1.newInstance()));
        assertTrue(m.getSequenceB1cList().isEmpty());
    }

    @Disabled("B1b1 and B1c cannot be uniquely identified in this context")
    @Test
    public void test1a() {
        MT535 m = new MT535();
        m.append(MT535.SequenceB.newInstance(MT535.SequenceB1b1.newInstance()));
        assertTrue(m.getSequenceB1cList().isEmpty());
    }

    /**
     * Sequence B1b1 and B1c use the same delimiter so we need to add parent sequence for unique find
     */
    @Test
    public void test1b() {
        MT535 m = new MT535();
        m.append(MT535.SequenceB1.newInstance());
        m.append(MT535.SequenceB1b1.newInstance());
        assertTrue(m.getSequenceB1cList().isEmpty());
    }

    /**
     * Sequence B1b1 and B1c use the same delimiter so we need to add parent sequence for unique find
     */
    @Test
    public void test2() {
        MT535 m = new MT535();
        m.append(MT535.SequenceB1b.newInstance());
        m.append(MT535.SequenceB1c.newInstance());
        assertTrue(m.getSequenceB1b1List().isEmpty());
    }

    /**
     * A quantity breakdown reported in a sub-balance (B1b1) is not a breakdown of the financial instrument (B1c)
     */
    @Test
    public void testSequenceB1cDoesNotIncludeB1b1() {
        String fin = "{1:F01AAAABEBBAXXX0000000000}{2:I535BBBBDEFFXXXXN}{4:\r\n"
                + ":16R:SUBSAFE\r\n"
                + ":16R:FIN\r\n"
                + ":35B:ISIN DE0005140008\r\n"
                + ":93B::AGGR//UNIT/1000,\r\n"
                + ":16R:SUBBAL\r\n"
                + ":93C::RSTR//UNIT/NAVL/300,\r\n"
                + ":16R:BREAK\r\n"
                + ":13B::LOTS//SUB1\r\n"
                + ":16S:BREAK\r\n"
                + ":16S:SUBBAL\r\n"
                + ":16R:BREAK\r\n"
                + ":13B::LOTS//FIN1\r\n"
                + ":16S:BREAK\r\n"
                + ":16S:FIN\r\n"
                + ":16R:FIN\r\n"
                + ":35B:ISIN DE0005190003\r\n"
                + ":93B::AGGR//UNIT/50,\r\n"
                + ":16R:SUBBAL\r\n"
                + ":93C::RSTR//UNIT/NAVL/50,\r\n"
                + ":16R:BREAK\r\n"
                + ":13B::LOTS//SUB2\r\n"
                + ":16S:BREAK\r\n"
                + ":16S:SUBBAL\r\n"
                + ":16S:FIN\r\n"
                + ":16S:SUBSAFE\r\n"
                + "-}";
        MT535 m = MT535.parse(fin);

        List<String> b1b1 =
                m.getSequenceB1b1List().stream().map(s -> s.getTagValue("13B")).collect(Collectors.toList());
        assertEquals(List.of(":LOTS//SUB1", ":LOTS//SUB2"), b1b1);

        List<String> b1c =
                m.getSequenceB1cList().stream().map(s -> s.getTagValue("13B")).collect(Collectors.toList());
        assertEquals(List.of(":LOTS//FIN1"), b1c);
    }
}
