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

import static com.prowidesoftware.swift.model.SwiftMessageUtils.calculateChecksum;
import static org.junit.jupiter.api.Assertions.*;

import com.prowidesoftware.swift.model.field.*;
import com.prowidesoftware.swift.model.mt.mt1xx.MT103;
import com.prowidesoftware.swift.model.mt.mt5xx.MT502;
import com.prowidesoftware.swift.model.mt.mt5xx.MT535;
import com.prowidesoftware.swift.model.mt.mt5xx.MT540;
import com.prowidesoftware.swift.model.mt.mt6xx.MT670;
import com.prowidesoftware.swift.utils.Lib;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class SwiftMessageUtilsTest {

    @Test
    public void testSplitByField15() {
        final SwiftMessage sm = new SwiftMessage(true);
        sm.getBlock4().append(Field15B.emptyTag()).append(Field32A.emptyTag());
        final Map<String, SwiftTagListBlock> map = SwiftMessageUtils.splitByField15(sm);
        assertNotNull(map);
        assertTrue(map.containsKey("B"));
        final SwiftTagListBlock list = map.get("B");
        assertNotNull(list);
        assertEquals(2, list.size());
    }

    @Test
    public void testSplitByField15LetterOption() {
        final SwiftMessage sm = new SwiftMessage(true);
        sm.getBlock4()
                .append(Field15A.emptyTag())
                .append(Field33A.emptyTag())
                .append(Field15B.emptyTag())
                .append(Field32A.emptyTag())
                .append(Field15B.emptyTag())
                .append(Field32B.emptyTag())
                .append(Field32B.emptyTag());

        List<SwiftTagListBlock> Bs = SwiftMessageUtils.splitByField15(sm, "B");
        assertNotNull(Bs);
        assertEquals(2, Bs.size());

        final SwiftTagListBlock list0 = Bs.get(0);
        assertNotNull(list0);
        assertEquals(2, list0.size());

        final SwiftTagListBlock list1 = Bs.get(1);
        assertNotNull(list1);
        assertEquals(3, list1.size());
    }

    @Test
    public void testSplitByField15LetterOptionIntercalado() {
        final SwiftMessage sm = new SwiftMessage(true);
        sm.getBlock4()
                .append(Field15A.emptyTag())
                .append(Field33A.emptyTag())
                .append(Field15B.emptyTag())
                .append(Field15C.emptyTag())
                .append(Field32A.emptyTag())
                .append(Field15B.emptyTag())
                .append(Field32B.emptyTag())
                .append(Field32B.emptyTag());

        List<SwiftTagListBlock> Bs = SwiftMessageUtils.splitByField15(sm, "B");
        assertNotNull(Bs);
        assertEquals(2, Bs.size());

        final SwiftTagListBlock list0 = Bs.get(0);
        assertNotNull(list0);
        assertEquals(1, list0.size());

        final SwiftTagListBlock list1 = Bs.get(1);
        assertNotNull(list1);
        assertEquals(3, list1.size());
    }

    @Test
    public void testSplitByField15LetterOptionPrimero() {
        final SwiftMessage sm = new SwiftMessage(true);
        sm.getBlock4()
                .append(Field15A.emptyTag())
                .append(Field33A.emptyTag())
                .append(Field15B.emptyTag())
                .append(Field15C.emptyTag())
                .append(Field32A.emptyTag())
                .append(Field15B.emptyTag())
                .append(Field32B.emptyTag())
                .append(Field32B.emptyTag());

        List<SwiftTagListBlock> Bs = SwiftMessageUtils.splitByField15(sm, "A");
        assertNotNull(Bs);
        assertEquals(1, Bs.size());

        final SwiftTagListBlock list0 = Bs.get(0);
        assertNotNull(list0);
        assertEquals(2, list0.size());
    }

    @Test
    public void testSplitByField15LetterOptionUltimo() {
        final SwiftMessage sm = new SwiftMessage(true);
        sm.getBlock4()
                .append(Field15A.emptyTag())
                .append(Field33A.emptyTag())
                .append(Field15B.emptyTag())
                .append(Field15C.emptyTag())
                .append(Field32A.emptyTag())
                .append(Field15B.emptyTag())
                .append(Field32B.emptyTag())
                .append(Field32B.emptyTag())
                .append(Field15D.emptyTag())
                .append(Field34B.emptyTag())
                .append(Field34B.emptyTag())
                .append(Field34B.emptyTag())
                .append(Field34B.emptyTag());

        List<SwiftTagListBlock> Bs = SwiftMessageUtils.splitByField15(sm, "D");
        assertNotNull(Bs);
        assertEquals(1, Bs.size());

        final SwiftTagListBlock list0 = Bs.get(0);
        assertNotNull(list0);
        assertEquals(5, list0.size());
    }

    @Test
    public void testCreateSubsequenceWithParentsB_502() {
        SwiftTagListBlock o = SwiftMessageUtils.createSubsequenceWithParents(
                MT502.class, "B", Field13A.emptyTag(), Field13B.emptyTag(), Field13C.emptyTag());
        assertEquals(5, o.size());
    }

    @Test
    public void testCreateSubsequenceWithParentsA() {
        SwiftTagListBlock o = SwiftMessageUtils.createSubsequenceWithParents(MT535.class, "A", Field13A.emptyTag());
        assertEquals(3, o.size());
    }

    @Test
    public void testCreateSubsequenceWithParentsA1() {
        SwiftTagListBlock o = SwiftMessageUtils.createSubsequenceWithParents(MT535.class, "A1", Field13A.emptyTag());
        assertEquals(5, o.size());
    }

    @Test
    public void testCreateSubsequenceWithParentsA1_order() {
        SwiftTagListBlock o = SwiftMessageUtils.createSubsequenceWithParents(MT535.class, "A1", Field13A.emptyTag());
        assertEquals(5, o.size());
        assertEquals(MT535.SequenceA.START_END_16RS, o.getTag(0).getValue());
        assertEquals(Field16R.NAME, o.getTag(0).getName());

        assertEquals(MT535.SequenceA1.START_END_16RS, o.getTag(1).getValue());
        assertEquals(Field16R.NAME, o.getTag(1).getName());

        assertEquals("13A", o.getTag(2).getName());

        assertEquals(MT535.SequenceA1.START_END_16RS, o.getTag(3).getValue());
        assertEquals(Field16S.NAME, o.getTag(3).getName());

        assertEquals(MT535.SequenceA.START_END_16RS, o.getTag(4).getValue());
        assertEquals(Field16S.NAME, o.getTag(4).getName());
    }

    @Test
    public void testCreateSubsequenceWithParentsB1b1() {
        SwiftTagListBlock o = SwiftMessageUtils.createSubsequenceWithParents(MT535.class, "B1b1", Field13A.emptyTag());
        assertEquals(9, o.size());
    }

    @Test
    public void testRemoveInnerSequences() {
        MT535 m = new MT535()
                .append(MT535.SequenceA.newInstance(
                        MT535.SequenceA1.newInstance(Field13C.tag("foo1")).append(Field13C.tag("foo2"))));
        SwiftTagListBlock sublist = SwiftMessageUtils.removeInnerSequences(m.getSequenceA());

        assertEquals(3, sublist.size());
        assertEquals("foo2", sublist.getTag(1).getValue());
    }

    @Test
    public void testAmountFromMessage() throws IOException {
        final String fin = "{1:F01CCRTIT2TX36A0000000000}{2:I101PPABPLPKXXXXN}{3:{108:YSGU193268223XXX}}{4:\n"
                + ":20:4C2W0S0V8AM6X7OH\n"
                + ":28D:00001/00001\n"
                + ":50H:/PL66160011270003012399999999\n"
                + "FOO\n"
                + ":30:131119\n"
                + ":21:ZCAR1HI1HF3STLJO\n"
                + ":32B:PLN2044,10\n"
                + ":59:/PL74175000090000000001905201\n"
                + "POLONIA FOO HOTEL\n"
                + "AL FOOLIMSKIE 45\n"
                + "00-692\n"
                + "PL WARSAWA\n"
                + ":70:1/34530/13\n"
                + ":71A:SHA\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("PLN", money.getCurrency());
        assertEquals(new BigDecimal("2044.10"), money.getAmount());
    }

    @Test
    public void testAmountFromACK() throws IOException {
        final String fin = "{1:F21BNPAFRPPZXXX0000000002}{4:{177:1702090741}{451:0}}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNull(money);
    }

    @Test
    public void testAmountFromACK2() throws IOException {
        final String fin =
                "{1:F21BNPAFRPPZXXX0000000002}{4:{177:1702090741}{451:0}}{1:F01BNPAFRPPZXXX0000000002}{2:I103BNPAFRPPXXXXN}{3:{108:REF1}}{4:\n"
                        + ":20:WITHMUR\n"
                        + "-}{5:{MAC:ABCD1234}{CHK:ABCDEF123456}}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNull(money);
    }

    @Test
    public void testAmountFromACK3() throws IOException {
        final String fin =
                "{1:F21BNPAFRPPZXXX0000000002}{4:{177:1702090741}{451:0}}{1:F01BNPAFRPPZXXX0000000002}{2:I103BNPAFRPPXXXXN}{3:{108:REF1}}{4:\n"
                        + ":20:WITHMUR\n"
                        + ":32A:251019USD1000,00\n"
                        + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("1000.00"), money.getAmount());
    }

    @Test
    public void testMoneyMT707() throws IOException {
        // field 34B is not part of the MT707 format since SRU2018, thus no main amount is defined,
        // even if a legacy message contains a 34B tag
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I707BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":32B:USD1000,\n"
                + ":33B:USD2000,\n"
                + ":34B:USD3000,\n"
                + "-}";
        assertNull(SwiftMessageUtils.money(SwiftMessage.parse(fin)));
    }

    @Test
    public void testMoneyMT744_34A() throws IOException {
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I744BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":34A:250820USD1234,56\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("1234.56"), money.getAmount());
    }

    @Test
    public void testMoneyMT744_34B() throws IOException {
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I744BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":34B:USD1234,56\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("1234.56"), money.getAmount());
    }

    @Test
    public void testMoneyMT750() throws IOException {
        // the main amount is the principal amount in field 32B, not the total amount claimed in 34B
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I750BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":32B:USD1000,\n"
                + ":33B:USD200,\n"
                + ":34B:USD1200,\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("1000"), money.getAmount());
    }

    @Test
    public void testMoneyMT752() throws IOException {
        // the main amount is the total amount advised in field 32B, not the net amount in 33a
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I752BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":23:PREADV\n"
                + ":32B:USD1000,\n"
                + ":33A:250820USD980,\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("1000"), money.getAmount());
    }

    @Test
    public void testMoneyMT760() throws IOException {
        // the main amount is the undertaking amount in field 32B
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I760BBBBUS33XXXXN}{4:\n"
                + ":15A:\n"
                + ":27:1/1\n"
                + ":22A:ISSU\n"
                + ":15B:\n"
                + ":20:FOO\n"
                + ":30:250820\n"
                + ":22D:DGAR\n"
                + ":40C:NONE\n"
                + ":23B:FIXD\n"
                + ":35G:If things happen\n"
                + ":50:The applicant\n"
                + ":51:The obligor\n"
                + ":52D:The issuer\n"
                + ":59:The beneficiary\n"
                + ":32B:USD5000,\n"
                + ":77U:The terms and conditions\n"
                + ":45L:The underlying transaction\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("5000"), money.getAmount());
    }

    @Test
    public void testMoneyMT760SequenceC() throws IOException {
        // when the optional sequence C (local undertaking details) also contains a 32B, the main
        // amount is still the undertaking amount in the first 32B occurrence (sequence B)
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I760BBBBUS33XXXXN}{4:\n"
                + ":15A:\n"
                + ":27:1/1\n"
                + ":22A:ISSU\n"
                + ":15B:\n"
                + ":20:FOO\n"
                + ":30:250820\n"
                + ":22D:DGAR\n"
                + ":40C:NONE\n"
                + ":23B:FIXD\n"
                + ":35G:If things happen\n"
                + ":50:The applicant\n"
                + ":52D:The issuer\n"
                + ":59:The beneficiary\n"
                + ":32B:USD5000,\n"
                + ":77U:The terms and conditions\n"
                + ":45L:The underlying transaction\n"
                + ":15C:\n"
                + ":22D:DGAR\n"
                + ":40C:NONE\n"
                + ":23B:FIXD\n"
                + ":35G:If local things happen\n"
                + ":50:The applicant\n"
                + ":59:The local beneficiary\n"
                + ":32B:EUR9999,\n"
                + ":77L:The local terms and conditions\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("5000"), money.getAmount());
    }

    @Test
    public void testMoneyMT765() throws IOException {
        // the main amount is the demand amount in field 32B
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I765BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":31C:250820\n"
                + ":32B:USD3000,\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("3000"), money.getAmount());
    }

    @Test
    public void testMoneyMT769() throws IOException {
        // the main amount is the amount outstanding in field 34B, the amount of charges in
        // fields 32a cannot be the main amount
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I769BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":32B:USD10,\n"
                + ":33B:USD500,\n"
                + ":34B:USD1500,\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("1500"), money.getAmount());
    }

    @Test
    public void testMoneyMT769WithoutAmountOutstanding() throws IOException {
        // when the optional 34B amount outstanding is absent there is no main amount, the
        // amount of charges in fields 32a must never be used as a fallback
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I769BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":32B:USD10,\n"
                + ":33B:USD500,\n"
                + "-}";
        assertNull(SwiftMessageUtils.money(SwiftMessage.parse(fin)));
    }

    @Test
    public void testMoneyMT747() throws IOException {
        // regression guard for the 34B group: MT747 main amount remains the 34B decrease of
        // documentary credit amount
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I747BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":30:250820\n"
                + ":34B:USD777,77\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("777.77"), money.getAmount());
    }

    @Test
    public void testMoneyMT786() throws IOException {
        // the main amount is the principal amount in field 32B
        final String fin = "{1:F01AAAAUS33AXXX0000000000}{2:I786BBBBUS33XXXXN}{4:\n"
                + ":20:FOO\n"
                + ":21:BAR\n"
                + ":32B:USD2000,\n"
                + "-}";
        Money money = SwiftMessageUtils.money(SwiftMessage.parse(fin));
        assertNotNull(money);
        assertEquals("USD", money.getCurrency());
        assertEquals(new BigDecimal("2000"), money.getAmount());
    }

    @Test
    public void testValueDate() throws IOException, ParseException {

        // MT305
        SwiftMessage sm = SwiftMessage.parse(Lib.readResource("MT305.fin"));
        Calendar date = SwiftMessageUtils.valueDate(sm);
        SimpleDateFormat sdf = new SimpleDateFormat("yyMMdd");
        assertEquals(date.getTime(), sdf.parse("201230"));

        // MT306
        sm = SwiftMessage.parse(Lib.readResource("MT306.fin"));
        date = SwiftMessageUtils.valueDate(sm);
        sdf = new SimpleDateFormat("yyyyMMdd");
        assertEquals(date.getTime(), sdf.parse("20080609"));

        // MT340
        sm = SwiftMessage.parse(Lib.readResource("MT340.fin"));
        date = SwiftMessageUtils.valueDate(sm);
        assertEquals(date.getTime(), sdf.parse("20000715"));

        // MT341
        sm = SwiftMessage.parse(Lib.readResource("MT341.fin"));
        date = SwiftMessageUtils.valueDate(sm);
        assertEquals(date.getTime(), sdf.parse("20000715"));

        // MT360
        sm = SwiftMessage.parse(Lib.readResource("MT360.fin"));
        date = SwiftMessageUtils.valueDate(sm);
        assertEquals(date.getTime(), sdf.parse("20070209"));

        // MT361
        sm = SwiftMessage.parse(Lib.readResource("MT361.fin"));
        date = SwiftMessageUtils.valueDate(sm);
        assertEquals(date.getTime(), sdf.parse("19941214"));

        // MT362
        sm = SwiftMessage.parse(Lib.readResource("MT362.fin"));
        date = SwiftMessageUtils.valueDate(sm);
        assertEquals(date.getTime(), sdf.parse("20090106"));
    }

    @Test
    public void testReference() {
        assertNull(SwiftMessageUtils.reference(null));

        // no reference
        MT103 mt = new MT103();
        assertNull(SwiftMessageUtils.reference(mt.getSwiftMessage()));

        // reference from MUR
        mt.getSwiftMessage().getBlock3().builder().setField108(new Field108("MUR1234"));
        assertEquals("MUR1234", SwiftMessageUtils.reference(mt.getSwiftMessage()));

        // reference from field 20
        mt.append(Field20.tag("REF1"));
        assertEquals("REF1", SwiftMessageUtils.reference(mt.getSwiftMessage()));

        // reference from field 20C:SEME
        MT540 mt2 = new MT540();
        mt2.append(Field20C.tag(":SEME//REF2"));
        assertEquals("REF2", SwiftMessageUtils.reference(mt2.getSwiftMessage()));

        MT670 mt3 = new MT670();
        mt3.append(Field20C.tag(":SEME//REF3"));
        assertEquals("REF3", SwiftMessageUtils.reference(mt3.getSwiftMessage()));
    }

    @Test
    public void testReferenceFromACK() throws IOException {
        final String fin =
                "{1:F21BNPAFRPPZXXX0000000002}{4:{177:1702090741}{451:0}}{1:F01BNPAFRPPZXXX0000000002}{2:I103BNPAFRPPXXXXN}{3:{108:REF1}}{4:\n"
                        + ":20:WITHMUR\n"
                        + "-}{5:{MAC:ABCD1234}{CHK:ABCDEF123456}}";
        SwiftMessage sm = SwiftMessage.parse(fin);
        String reference = SwiftMessageUtils.reference(sm);
        assertEquals("WITHMUR", reference);
    }

    @Test
    public void testReferenceFromACK2() throws IOException {
        final String fin =
                "{1:F21BNPAFRPPZXXX0000000002}{4:{177:1702090741}{451:0}}{1:F01BNPAFRPPZXXX0000000002}{2:I103BNPAFRPPXXXXN}{3:{108:REF1}}{4:\n"
                        + ":23E:CRED\n"
                        + "-}{5:{MAC:ABCD1234}{CHK:ABCDEF123456}}";
        SwiftMessage sm = SwiftMessage.parse(fin);
        String reference = SwiftMessageUtils.reference(sm);
        assertEquals("REF1", reference);
    }

    @Test
    public void testReferenceFromACK3() throws IOException {
        final String fin =
                "{1:F21BNPAFRPPZXXX0000000002}{4:{177:1702090741}{451:0}}{1:F01BNPAFRPPZXXX0000000002}{2:I103BNPAFRPPXXXXN}{3:{108:REF1}}";
        SwiftMessage sm = SwiftMessage.parse(fin);
        String reference = SwiftMessageUtils.reference(sm);
        assertEquals("REF1", reference);
    }

    @Test
    public void testValueDateFromACK() throws IOException {
        final String fin =
                "{1:F21BNPAFRPPZXXX0000000002}{4:{177:1702090741}{451:0}}{1:F01BNPAFRPPZXXX0000000002}{2:I103BNPAFRPPXXXXN}{3:{108:REF1}}{4:\n"
                        + ":20:WITHMUR\n"
                        + ":32A:251019USD1000,00\n"
                        + "-}{5:{MAC:ABCD1234}{CHK:ABCDEF123456}}";
        SwiftMessage sm = SwiftMessage.parse(fin);
        Calendar date = SwiftMessageUtils.valueDate(sm);
        assertEquals(2025, date.get(Calendar.YEAR));
        assertEquals(Calendar.OCTOBER, date.get(Calendar.MONTH));
        assertEquals(19, date.get(Calendar.DAY_OF_MONTH));
    }

    @Test
    void testCalculateChecksumLength() throws IOException {
        SwiftMessage msg = SwiftMessage.parse(Lib.readResource("MT362.fin"));
        String s = calculateChecksum(msg);
        assertEquals(s.length(), 32);
    }

    @Test
    void testSenderAndReceiverExtractionOutgoingMT() throws IOException {
        String fin = "{1:F01AAAAIT2TX36A0000000000}{2:I101BBBBPLPKXXXXN}{4:\n" + ":20:4C2W0S0V8AM6X7OH\n" + "-}";
        SwiftMessage sm = SwiftMessage.parse(fin);
        assertEquals("AAAAIT2TX36A", SwiftMessageUtils.sender(sm));
        assertEquals("BBBBPLPKXXXX", SwiftMessageUtils.receiver(sm));
    }

    @Test
    void testSenderAndReceiverExtractionIncomingMT() throws IOException {
        String fin = "{1:F01AAAAARYYAXXX8687502912}{2:O2021531051104BBBBESMMAXXX54308192420511041531N}{4:\n"
                + ":20:FTR3836472 01\n"
                + "-}\n";
        SwiftMessage sm = SwiftMessage.parse(fin);
        assertEquals("BBBBESMMAXXX", SwiftMessageUtils.sender(sm));
        assertEquals("AAAAARYYAXXX", SwiftMessageUtils.receiver(sm));
    }

    @Test
    void testReceiverExtractionACK() throws IOException {
        String fin = "{1:F21AAAAUS33AXXX0344000050}{4:{177:2505291057}{451:0}{108:9CB44CDCCB763E17}}";
        SwiftMessage sm = SwiftMessage.parse(fin);
        assertEquals("AAAAUS33AXXX", SwiftMessageUtils.receiver(sm));
        assertNull(SwiftMessageUtils.sender(sm));
    }

    @Test
    void testReceiverExtractionACKWithOriginalMessageCopy() throws IOException {
        String fin =
                "{1:F21AAAAUS33AXXX0344000050}{4:{177:2505291057}{451:0}}{1:F01AAAAUS33AXXX0344000050}{2:I103BBBBIDJ1X0J6N}{4:\n"
                        + ":20:TBEXO200909031\n"
                        + "-}";
        SwiftMessage sm = SwiftMessage.parse(fin);
        assertEquals("AAAAUS33AXXX", SwiftMessageUtils.receiver(sm));
        // ACK does not have a sender, however we parse as sender the counterparty of the original message
        assertEquals("BBBBIDJ1X0J6", SwiftMessageUtils.sender(sm));
    }
}
