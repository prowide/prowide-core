/*
 * Copyright 2006-2026 Prowide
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

public class PartyIdentifierTest {

    @Test
    public void bicHasNoScheme() {
        PartyIdentifier bic = PartyIdentifier.bic("AAAAUS33XXX");
        assertTrue(bic.isBic());
        assertNull(bic.getScheme());
        assertEquals("AAAAUS33XXX", bic.getValue());
        assertEquals("AAAAUS33XXX", bic.toString());
        // a blank scheme is a BIC as well, never an unknown scheme
        assertEquals(bic, PartyIdentifier.of(" ", "AAAAUS33XXX"));
    }

    @Test
    public void theIdentityIsTheSchemeAndTheValue() {
        PartyIdentifier aba = PartyIdentifier.of("USABA", "026009593");
        assertFalse(aba.isBic());
        assertEquals("USABA/026009593", aba.toString());
        assertEquals(aba, PartyIdentifier.of("USABA", "026009593"));
        assertEquals(aba.hashCode(), PartyIdentifier.of("USABA", "026009593").hashCode());
        assertNotEquals(aba, PartyIdentifier.of("OTHER", "026009593"));
        assertNotEquals(aba, PartyIdentifier.bic("026009593"));
    }

    @Test
    public void theValueIsRequired() {
        assertThrows(NullPointerException.class, () -> PartyIdentifier.bic(null));
        assertThrows(NullPointerException.class, () -> PartyIdentifier.of("USABA", " "));
    }
}
