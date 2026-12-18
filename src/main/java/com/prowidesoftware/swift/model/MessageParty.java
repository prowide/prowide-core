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

import java.io.Serializable;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;

/**
 * Identification of a message party (sender or receiver) as the pair of an identification scheme and the
 * identifier within that scheme.
 *
 * <p>The scheme is null when the identifier is a BIC, which is the case for every MT and for the MX messages
 * with a BIC in the business header. For a party identified by a clearing system member identification, the
 * scheme is the clearing system code (for example USABA or USPID) and the value is the member identification.
 *
 * <p>The identity of a party is the pair: the same value under two different schemes identifies two different
 * parties, so the value alone must not be compared when the scheme is present.
 *
 * <p>A null scheme means BIC and nothing else, it is never used for an unknown scheme.
 *
 * <h2>Examples</h2>
 *
 * <p>A party identified by a BIC, as in every MT and in an MX business header:
 * <pre>{@code
 * MessageParty.bic("AAAAUS33XXX");            // toString(): AAAAUS33XXX, isBic(): true
 * }</pre>
 *
 * <p>A party identified by its clearing system member identification, taken from an ISO 20022 agent such as:
 * <pre>{@code
 * <InstgAgt>
 *   <FinInstnId>
 *     <ClrSysMmbId>
 *       <ClrSysId><Cd>USABA</Cd></ClrSysId>
 *       <MmbId>026009593</MmbId>
 *     </ClrSysMmbId>
 *   </FinInstnId>
 * </InstgAgt>
 * }</pre>
 * is created with the clearing system code as the scheme and the member identification as the value:
 * <pre>{@code
 * MessageParty.of("USABA", "026009593");      // Fedwire routing number, toString(): USABA/026009593
 * MessageParty.of("USPID", "0959");           // CHIPS participant identifier
 * MessageParty.of("GBDSC", "401276");         // UK domestic sort code
 * MessageParty.of("DEBLZ", "37040044");       // German Bankleitzahl
 * MessageParty.of("CACPA", "000312345");      // Canadian Payments Association routing number
 * }</pre>
 *
 * <p>The codes above belong to the ISO 20022 external code list ExternalClearingSystemIdentification1Code. A
 * proprietary clearing system identification (ClrSysId/Prtry) is used as the scheme in the same way. A member
 * identification that comes without any clearing system identification has no scheme to pair with, and must not
 * be created with a null scheme, since that would read as a BIC.
 *
 * @since 10.3.21
 */
public final class MessageParty implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String scheme;
    private final String value;

    private MessageParty(final String scheme, final String value) {
        this.scheme = StringUtils.trimToNull(scheme);
        this.value = Objects.requireNonNull(StringUtils.trimToNull(value), "the party identifier value is required");
    }

    /**
     * Creates the identifier of a party identified by a BIC, with a null scheme.
     *
     * @param bic the BIC code, not blank
     * @return the identifier with a null scheme
     * @throws NullPointerException if the BIC is null or blank
     */
    public static MessageParty bic(final String bic) {
        return new MessageParty(null, bic);
    }

    /**
     * Creates the identifier of a party within the given identification scheme.
     *
     * @param scheme the identification scheme, such as a clearing system code; null or blank for a BIC
     * @param value  the identifier within the scheme, not blank
     * @return the identifier
     * @throws NullPointerException if the value is null or blank
     */
    public static MessageParty of(final String scheme, final String value) {
        return new MessageParty(scheme, value);
    }

    /**
     * @return the identification scheme, or null when the value is a BIC
     */
    public String getScheme() {
        return scheme;
    }

    /**
     * @return the identifier within the scheme, never null
     */
    public String getValue() {
        return value;
    }

    /**
     * @return true when the party is identified by a BIC, meaning the scheme is null
     */
    public boolean isBic() {
        return scheme == null;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (!(o instanceof MessageParty)) return false;
        final MessageParty that = (MessageParty) o;
        return Objects.equals(scheme, that.scheme) && value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(scheme, value);
    }

    /**
     * @return the value for a BIC, or scheme/value otherwise, for example USABA/026009593
     */
    @Override
    public String toString() {
        return scheme == null ? value : scheme + "/" + value;
    }
}
