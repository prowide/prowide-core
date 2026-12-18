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

/**
 * Test for {@link AbstractSwiftMessage} model API
 *
 * @since 7.8.4
 */
public class AbstractSwiftMessageTest {

    @Test
    public void match() {
        MtSwiftMessage msg = new MtSwiftMessage();
        assertFalse(msg.match(""));
        assertFalse(msg.match(null));

        msg.setIdentifier("");
        assertFalse(msg.match(""));
        assertFalse(msg.match(null));

        msg.setIdentifier("fin.103");
        assertFalse(msg.match(""));
        assertFalse(msg.match(null));
        assertTrue(msg.match("fin.103"));
        assertTrue(msg.match("fin.103|fin.102"));
        assertTrue(msg.match("fin.*"));
        assertFalse(msg.match("fin.*STP"));

        msg.setIdentifier("camt.002.002.01");
        assertTrue(msg.match("camt.*"));
        assertTrue(msg.match("camt.*01"));
        assertTrue(msg.match("camt\\..*01"));
    }

    @Test
    public void category() {
        MtSwiftMessage mt = new MtSwiftMessage();
        assertEquals("", mt.getCategory());

        mt.setIdentifier("");
        assertEquals("", mt.getCategory());

        mt.setIdentifier("fin.103");
        assertEquals("1", mt.getCategory());
    }

    @Test
    public void copyTo() {
        String fin =
                "{1:F01ABCDEFGHAXXX8669486760}{2:I103XYZWABCDXXXXN}{3:{108:REF123}{121:eb6305c9-1f7f-49de-aed0-16487c27b42d}}{4:\n"
                        + ":20:REFERENCE123\n"
                        + ":23B:CRED\n"
                        + ":32A:251018EUR1234,56\n"
                        + ":50K:/12345678\n"
                        + "ORDERING CUSTOMER\n"
                        + ":59:/87654321\n"
                        + "BENEFICIARY\n"
                        + ":71A:OUR\n"
                        + "-}";

        MtSwiftMessage source = MtSwiftMessage.parse(fin);

        MtSwiftMessage target = new MtSwiftMessage();
        source.copyTo(target);

        assertEquals(source.getMessage(), target.getMessage());
        assertEquals(source.getIdentifier(), target.getIdentifier());
        assertEquals(source.getSender(), target.getSender());
        assertEquals(source.getReceiver(), target.getReceiver());
        assertEquals(source.getDirection(), target.getDirection());
        assertEquals(source.getChecksum(), target.getChecksum());
        assertEquals(source.getChecksumBody(), target.getChecksumBody());
        assertEquals(source.getReference(), target.getReference());
        assertEquals(source.getCurrency(), target.getCurrency());
        assertEquals(source.getAmount(), target.getAmount());
        assertEquals(source.getValueDate(), target.getValueDate());
        assertEquals(source.getUetr(), target.getUetr());
        assertEquals("eb6305c9-1f7f-49de-aed0-16487c27b42d", target.getUetr());
    }

    @Test
    public void addStatusRecordsCreatedByOnTheFirstStatusOnly() {
        MtSwiftMessage msg = new MtSwiftMessage();
        assertNull(msg.getCreatedBy());
        assertNull(msg.getUpdatedBy());

        msg.addStatus(new SwiftMessageStatusInfo("loaded", "alice", "LOADED"));
        assertEquals("alice", msg.getCreatedBy());
        assertEquals("alice", msg.getUpdatedBy());

        msg.addStatus(new SwiftMessageStatusInfo("verified", "bob", "VERIFIED"));
        assertEquals("alice", msg.getCreatedBy());
        assertEquals("bob", msg.getUpdatedBy());
    }

    @Test
    public void addStatusRecoversCreatedByFromTheFirstStatusOfAnExistingTrail() {
        // a message stored before the attributes existed: it has a trail, and no created by
        MtSwiftMessage msg = new MtSwiftMessage();
        msg.getStatusTrail().add(new SwiftMessageStatusInfo("loaded", "alice", "LOADED"));
        msg.getStatusTrail().add(new SwiftMessageStatusInfo("verified", "bob", "VERIFIED"));
        assertNull(msg.getCreatedBy());

        msg.addStatus(new SwiftMessageStatusInfo("authorized", "carol", "AUTHORIZED"));
        assertEquals("alice", msg.getCreatedBy());
        assertEquals("carol", msg.getUpdatedBy());
    }

    @Test
    public void addStatusDoesNotTakeALaterStatusForTheCreation() {
        // the first status has no user, as for a message received from a channel
        MtSwiftMessage msg = new MtSwiftMessage();
        msg.addStatus(new SwiftMessageStatusInfo("received", null, "RECEIVED"));
        assertNull(msg.getCreatedBy());

        msg.addStatus(new SwiftMessageStatusInfo("authorized", "carol", "AUTHORIZED"));
        assertNull(msg.getCreatedBy());
        assertEquals("carol", msg.getUpdatedBy());
    }

    @Test
    public void addStatusKeepsACreatedByAlreadySet() {
        MtSwiftMessage msg = new MtSwiftMessage();
        msg.setCreatedBy("alice");
        msg.addStatus(new SwiftMessageStatusInfo("loaded", "bob", "LOADED"));
        assertEquals("alice", msg.getCreatedBy());
        assertEquals("bob", msg.getUpdatedBy());
    }

    @Test
    public void copyToCarriesTheNewAttributes() {
        MtSwiftMessage source = new MtSwiftMessage();
        source.getStatusTrail().add(new SwiftMessageStatusInfo("loaded", "alice", "LOADED"));
        source.addStatus(new SwiftMessageStatusInfo("verified", "bob", "VERIFIED"));
        source.setSubType("STP");
        source.updateSender(MessageParty.of("USABA", "026009593"));
        source.updateReceiver(MessageParty.bic("BBBBUS33XXX"));

        MtSwiftMessage target = new MtSwiftMessage();
        target.setCreatedBy("stale");
        target.setUpdatedBy("stale");
        source.copyTo(target);

        assertEquals("alice", target.getCreatedBy());
        assertEquals("bob", target.getUpdatedBy());
        assertEquals("STP", target.getSubType());
        assertEquals(MessageParty.of("USABA", "026009593"), target.senderParty());
        assertEquals(MessageParty.bic("BBBBUS33XXX"), target.receiverParty());
        assertNull(target.getReceiverScheme());

        MtSwiftMessage empty = new MtSwiftMessage();
        empty.copyTo(target);
        assertNull(target.getCreatedBy());
        assertNull(target.getUpdatedBy());
        assertNull(target.senderParty());
    }

    @Test
    public void copyToCopiesCreatedByAndUpdatedByAsTheyAre() {
        // set by the caller, and different from the users of the trail
        MtSwiftMessage source = new MtSwiftMessage();
        source.setCreatedBy("alice");
        source.addStatus(new SwiftMessageStatusInfo("loaded", "bob", "LOADED"));
        source.setUpdatedBy("carol");

        MtSwiftMessage target = new MtSwiftMessage();
        source.copyTo(target);
        assertEquals("alice", target.getCreatedBy());
        assertEquals("carol", target.getUpdatedBy());

        // no trail, as in a message read from JSON
        MtSwiftMessage noTrail = new MtSwiftMessage();
        noTrail.setCreatedBy("alice");
        noTrail.setUpdatedBy("bob");
        noTrail.copyTo(target);
        assertEquals("alice", target.getCreatedBy());
        assertEquals("bob", target.getUpdatedBy());

        // a message stored before the attributes existed stays without them in the copy
        MtSwiftMessage old = new MtSwiftMessage();
        old.getStatusTrail().add(new SwiftMessageStatusInfo("loaded", "alice", "LOADED"));
        old.copyTo(target);
        assertNull(target.getCreatedBy());
        assertNull(target.getUpdatedBy());
        assertEquals(1, target.getStatusTrail().size());
    }

    @Test
    public void newAttributesAreNotPartOfEquals() {
        MtSwiftMessage a = new MtSwiftMessage();
        MtSwiftMessage b = new MtSwiftMessage();
        b.setLastModified(a.getLastModified());
        b.setCreationDate(a.getCreationDate());
        assertEquals(a, b);

        b.setSubType("STP");
        b.setSenderScheme("USABA");
        b.setReceiverScheme("USPID");
        b.setCreatedBy("alice");
        b.setUpdatedBy("bob");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
}
