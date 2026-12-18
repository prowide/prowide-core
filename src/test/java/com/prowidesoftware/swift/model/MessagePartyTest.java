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
package com.prowidesoftware.swift.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class MessagePartyTest {

    @Test
    public void bicHasNoScheme() {
        MessageParty bic = MessageParty.bic("AAAAUS33XXX");
        assertTrue(bic.isBic());
        assertNull(bic.getScheme());
        assertEquals("AAAAUS33XXX", bic.getValue());
        assertEquals("AAAAUS33XXX", bic.toString());
        // a blank scheme is a BIC as well, never an unknown scheme
        assertEquals(bic, MessageParty.of(" ", "AAAAUS33XXX"));
    }

    @Test
    public void theIdentityIsTheSchemeAndTheValue() {
        MessageParty aba = MessageParty.of("USABA", "026009593");
        assertFalse(aba.isBic());
        assertEquals("USABA/026009593", aba.toString());
        assertEquals(aba, MessageParty.of("USABA", "026009593"));
        assertEquals(aba.hashCode(), MessageParty.of("USABA", "026009593").hashCode());
        assertNotEquals(aba, MessageParty.of("OTHER", "026009593"));
        assertNotEquals(aba, MessageParty.bic("026009593"));
    }

    @Test
    public void theValueIsRequired() {
        assertThrows(NullPointerException.class, () -> MessageParty.bic(null));
        assertThrows(NullPointerException.class, () -> MessageParty.of("USABA", " "));
    }
}
