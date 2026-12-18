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
package com.prowidesoftware.swift.model.mt;

import static org.junit.jupiter.api.Assertions.*;

import com.prowidesoftware.swift.model.AbstractMessage;
import com.prowidesoftware.swift.model.MessageMetadataStrategy;
import com.prowidesoftware.swift.model.MessageParty;
import com.prowidesoftware.swift.model.Money;
import com.prowidesoftware.swift.model.MtSwiftMessage;
import com.prowidesoftware.swift.model.SwiftMessageUtils;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class DefaultMtMetadataStrategyTest {

    @Test
    public void testParseMt() throws IOException {
        AbstractMT mt = AbstractMT.parse("{1:F01AGBLLT2XAXXX1012000002}{2:I103TESTARZZXXXXN}{3:{108:MYMUR123458}}{4:\n"
                + ":20:TEST\n"
                + ":32A:090903USD23453,"
                + "-}");
        DefaultMtMetadataStrategy strategy = new DefaultMtMetadataStrategy();

        assertEquals("TEST", strategy.reference(mt).orElse(null));

        Money money = strategy.amount(mt).orElse(null);
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("23453"), money.getAmount());

        Calendar valueDate = strategy.valueDate(mt).orElse(null);
        assertNotNull(valueDate);
        assertEquals(2009, valueDate.get(Calendar.YEAR));
        assertEquals(Calendar.SEPTEMBER, valueDate.get(Calendar.MONTH));
        assertEquals(3, valueDate.get(Calendar.DAY_OF_MONTH));

        assertNull(strategy.tradeDate(mt).orElse(null));

        assertEquals("AGBLLT2XXXX", strategy.sender(mt).orElse(null));
        assertEquals("TESTARZZXXX", strategy.receiver(mt).orElse(null));

        assertEquals("fin.103", strategy.identifier(mt).orElse(null));
    }

    @Test
    public void testParseAck() throws IOException {
        AbstractMT mt = AbstractMT.parse("{1:F21AAAALT2XAXXX0000000000}{4:{177:1903250612}{451:0}{108:MYMUR123458}}");

        DefaultMtMetadataStrategy strategy = new DefaultMtMetadataStrategy();

        assertEquals("MYMUR123458", strategy.reference(mt).orElse(null));
        assertNull(strategy.amount(mt).orElse(null));
        assertNull(strategy.valueDate(mt).orElse(null));
        assertNull(strategy.tradeDate(mt).orElse(null));

        // the receiver and sender are swapped in the ACK because the ACK is sent by the SWIFT interface back to the
        // sender of the original message. From the ACK perspective, the original sender is the receiver of the ACK.
        assertEquals("AAAALT2XXXX", strategy.receiver(mt).orElse(null));

        // the ACK itself (service 21) does not have a sender (it is sent by the SWIFT interface)
        assertNull(strategy.sender(mt).orElse(null));

        assertEquals("ACK", strategy.identifier(mt).orElse(null));
    }

    @Test
    public void testParseNak() throws IOException {
        AbstractMT mt = AbstractMT.parse("{1:F21AAAALT2XAXXX0000000000}{4:{177:1903250612}{451:1}{108:MYMUR123458}}");

        DefaultMtMetadataStrategy strategy = new DefaultMtMetadataStrategy();

        assertEquals("MYMUR123458", strategy.reference(mt).orElse(null));
        assertNull(strategy.amount(mt).orElse(null));
        assertNull(strategy.valueDate(mt).orElse(null));
        assertNull(strategy.tradeDate(mt).orElse(null));

        // the receiver and sender are swapped in the ACK because the ACK is sent by the SWIFT interface back to the
        // sender of the original message. From the ACK perspective, the original sender is the receiver of the ACK.
        assertEquals("AAAALT2XXXX", strategy.receiver(mt).orElse(null));

        // the ACK itself (service 21) does not have a sender (it is sent by the SWIFT interface)
        assertNull(strategy.sender(mt).orElse(null));

        assertEquals("NAK", strategy.identifier(mt).orElse(null));
    }

    @Test
    public void testParseAckWithOriginalMessageCopy() throws IOException {
        AbstractMT mt = AbstractMT.parse(
                "{1:F21AAAALT2XAXXX0000000000}{4:{177:1903250612}{451:0}}{1:F01AAAALT2XAXXX1012000002}{2:I103BBBBARZZXXXXN}{4:\n"
                        + ":20:TEST\n"
                        + ":32A:090903USD23453,"
                        + "-}");

        DefaultMtMetadataStrategy strategy = new DefaultMtMetadataStrategy();

        assertEquals("TEST", strategy.reference(mt).orElse(null));

        // the original message is included in the ACK, we can extract the amount from it
        Money money = strategy.amount(mt).orElse(null);
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("23453"), money.getAmount());

        // the original message is included in the ACK, we can extract the value date from it
        Calendar valueDate = strategy.valueDate(mt).orElse(null);
        assertNotNull(valueDate);
        assertEquals(2009, valueDate.get(Calendar.YEAR));
        assertEquals(Calendar.SEPTEMBER, valueDate.get(Calendar.MONTH));
        assertEquals(3, valueDate.get(Calendar.DAY_OF_MONTH));

        assertNull(strategy.tradeDate(mt).orElse(null));

        // the receiver and sender are swapped in the ACK because the ACK is sent by the SWIFT interface back to the
        // sender of the original message. From the ACK perspective, the original sender is the receiver of the ACK.
        assertEquals("AAAALT2XXXX", strategy.receiver(mt).orElse(null));

        // the ACK itself (service 21) does not have a sender (it is sent by the SWIFT interface) however for
        // convenience
        // we extract as sender the counterparty BIC in the original message
        assertEquals("BBBBARZZXXX", strategy.sender(mt).orElse(null));

        assertEquals("ACK", strategy.identifier(mt).orElse(null));
    }

    @Test
    public void testInvalidSenderInputMessage() {
        MtSwiftMessage mt = MtSwiftMessage.parse(
                "{1:F01AAAAAAAAAAAA1234567890}{2:I199CHASUS33XXXXN}{4:\n" + ":20:REF987654FFF\n" + "-}");

        assertNotNull(mt.getReceiver());
        assertEquals("CHASUS33XXX", mt.getReceiver());

        assertNotNull(mt.getSender());
        assertEquals("AAAAAAAAAAA", mt.getSender());
    }

    @Test
    public void testInvalidReceiverInputMessage() {
        MtSwiftMessage mt = MtSwiftMessage.parse(
                "{1:F01CHASUS33AXXX1234567890}{2:I199AAAAAAAAAAAAN}{4:\n" + ":20:REF987654FFF\n" + "-}");

        assertNotNull(mt.getSender());
        assertEquals("CHASUS33XXX", mt.getSender());

        assertNotNull(mt.getReceiver());
        assertEquals("AAAAAAAAAAA", mt.getReceiver());
    }

    @Test
    public void testInvalidSenderOutputMessage() {
        MtSwiftMessage mt = MtSwiftMessage.parse(
                "{1:F01CHASUS33XXXX1234567890}{2:O1990811060227AAAAAAAAAAAA55529746000602270811N}{4:\n"
                        + ":20:REF987654FFF\n" + "-}");

        assertNotNull(mt.getSender());
        assertEquals("AAAAAAAAAAA", mt.getSender());

        assertNotNull(mt.getReceiver());
        assertEquals("CHASUS33XXX", mt.getReceiver());
    }

    @Test
    public void testInvalidReceiverOutputMessage() {
        MtSwiftMessage mt = MtSwiftMessage.parse(
                "{1:F01CHASUS33AXXX1234567890}{2:O1990811060227AAAAAAAAAAAA55529746000602270811N}{4:\n"
                        + ":20:REF987654FFF\n" + "-}");

        assertNotNull(mt.getReceiver());
        assertEquals("CHASUS33XXX", mt.getReceiver());

        assertNotNull(mt.getSender());
        assertEquals("AAAAAAAAAAA", mt.getSender());
    }

    @Test
    public void testChecksum() throws IOException {
        AbstractMT mt = AbstractMT.parse("{1:F01AGBLLT2XAXXX1012000002}{2:I103TESTARZZXXXXN}{3:{108:MYMUR123458}}{4:\n"
                + ":20:TEST\n"
                + ":32A:090903USD23453,"
                + "-}");
        DefaultMtMetadataStrategy strategy = new DefaultMtMetadataStrategy();

        String checksum = strategy.checksum(mt);
        assertNotNull(checksum);
        assertEquals(32, checksum.length());

        // verify it matches the direct SwiftMessageUtils computation
        assertEquals(SwiftMessageUtils.calculateChecksum(mt.getSwiftMessage()), checksum);
    }

    @Test
    public void testChecksumBody() throws IOException {
        AbstractMT mt = AbstractMT.parse("{1:F01AGBLLT2XAXXX1012000002}{2:I103TESTARZZXXXXN}{3:{108:MYMUR123458}}{4:\n"
                + ":20:TEST\n"
                + ":32A:090903USD23453,"
                + "-}");
        DefaultMtMetadataStrategy strategy = new DefaultMtMetadataStrategy();

        String checksumBody = strategy.checksumBody(mt);
        assertNotNull(checksumBody);
        assertEquals(32, checksumBody.length());

        // verify it matches the direct SwiftMessageUtils computation on block 4
        assertEquals(SwiftMessageUtils.calculateChecksum(mt.getSwiftMessage().getBlock4()), checksumBody);

        // checksum and checksumBody should differ (headers are excluded from body checksum)
        assertNotEquals(strategy.checksum(mt), checksumBody);
    }

    @Test
    public void testChecksumWithNullMessage() {
        DefaultMtMetadataStrategy strategy = new DefaultMtMetadataStrategy();
        assertNull(strategy.checksum(null));
        assertNull(strategy.checksumBody(null));
    }

    @Test
    public void testChecksumDelegationFromMtSwiftMessage() {
        MtSwiftMessage mtSwiftMessage =
                MtSwiftMessage.parse("{1:F01AGBLLT2XAXXX1012000002}{2:I103TESTARZZXXXXN}{3:{108:MYMUR123458}}{4:\n"
                        + ":20:TEST\n"
                        + ":32A:090903USD23453,"
                        + "-}");

        // checksum and checksumBody should be populated via the strategy
        assertNotNull(mtSwiftMessage.getChecksum());
        assertNotNull(mtSwiftMessage.getChecksumBody());
        assertEquals(32, mtSwiftMessage.getChecksum().length());
        assertEquals(32, mtSwiftMessage.getChecksumBody().length());
        assertNotEquals(mtSwiftMessage.getChecksum(), mtSwiftMessage.getChecksumBody());
    }

    @Test
    public void testMalformedBlock2() {
        // block 2 has the structure of an Input block, but the block direction is set to "O" for Output
        MtSwiftMessage mt = MtSwiftMessage.parse(
                "{1:F01CHASUS33AXXX1234567890}{2:O199AAAAAAAAAAAAN}{4:\n" + ":20:REF987654FFF\n" + "-}");

        assertNotNull(mt.getReceiver());
        assertEquals("CHASUS33XXX", mt.getReceiver());

        // sender BIC cannot be parsed from the malformed block 2
        assertNull(mt.getSender());
    }

    @Test
    public void testSubTypeIsTheVariantAndIsClearedWhenTheMessageHasNone() {
        final String body = "{4:\n" + ":20:REF\n" + ":23B:CRED\n" + ":32A:090903USD23453,\n" + "-}";
        MtSwiftMessage mt =
                MtSwiftMessage.parse("{1:F01AAAAUS33AXXX0344000050}{2:I103BBBBUS33XXXXN}{3:{119:STP}}" + body);
        assertEquals("fin.103.STP", mt.getIdentifier());
        assertEquals("STP", mt.getSubType());

        mt.updateFromFIN("{1:F01AAAAUS33AXXX0344000050}{2:I202BBBBUS33XXXXN}{3:{119:COV}}" + body);
        assertEquals("COV", mt.getSubType());

        mt.updateFromFIN("{1:F01AAAAUS33AXXX0344000050}{2:I103BBBBUS33XXXXN}" + body);
        assertEquals("fin.103", mt.getIdentifier());
        assertNull(mt.getSubType());
    }

    @Test
    public void testSenderAndReceiverAreBicsWithNoScheme() {
        MtSwiftMessage mt =
                MtSwiftMessage.parse("{1:F01AAAAUS33AXXX0344000050}{2:I103BBBBUS33XXXXN}{4:\n" + ":20:REF\n" + "-}");
        assertEquals(MessageParty.bic("AAAAUS33XXX"), mt.senderParty());
        assertEquals(MessageParty.bic("BBBBUS33XXX"), mt.receiverParty());
        assertNull(mt.getSenderScheme());
        assertNull(mt.getReceiverScheme());
    }

    @Test
    public void testCustomStrategyWithoutTheNewMethodsKeepsWorking() {
        // a strategy written before senderParty, receiverParty and subType existed
        MessageMetadataStrategy legacy = new DefaultMtMetadataStrategy() {
            @Override
            public Optional<String> sender(AbstractMessage message) {
                return Optional.of("CCCCUS33XXX");
            }

            @Override
            public Optional<String> subType(AbstractMessage message) {
                return Optional.empty();
            }
        };
        MtSwiftMessage mt = new MtSwiftMessage(
                "{1:F01AAAAUS33AXXX0344000050}{2:I103BBBBUS33XXXXN}{3:{119:STP}}{4:\n" + ":20:REF\n" + "-}", legacy);
        assertEquals("CCCCUS33XXX", mt.getSender());
        assertNull(mt.getSenderScheme());
        assertNull(mt.getSubType());
    }

    @Test
    public void testStrategyImplementingTheInterfaceWithSenderOnly() {
        // written against the interface before senderParty, receiverParty and subType existed
        MessageMetadataStrategy legacy = new MessageMetadataStrategy() {
            @Override
            public Optional<String> reference(AbstractMessage message) {
                return Optional.empty();
            }

            @Override
            public Optional<Money> amount(AbstractMessage message) {
                return Optional.empty();
            }

            @Override
            public Optional<Calendar> valueDate(AbstractMessage message) {
                return Optional.empty();
            }

            @Override
            public Optional<Calendar> tradeDate(AbstractMessage message) {
                return Optional.empty();
            }

            @Override
            public Optional<String> sender(AbstractMessage message) {
                return Optional.of("CCCCUS33XXX");
            }
        };
        MtSwiftMessage mt = new MtSwiftMessage(
                "{1:F01AAAAUS33AXXX0344000050}{2:I103BBBBUS33XXXXN}{3:{119:STP}}{4:\n" + ":20:REF\n" + "-}", legacy);
        assertEquals("CCCCUS33XXX", mt.getSender());
        assertNull(mt.getSenderScheme());
        // the sub-type comes from the strategy only, so such a strategy yields none
        assertNull(mt.getSubType());
    }
}
