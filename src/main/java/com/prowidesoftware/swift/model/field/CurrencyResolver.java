/*
 * Copyright 2006-2023 Prowide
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

import com.prowidesoftware.swift.utils.ResolverUtils;
import com.prowidesoftware.swift.utils.SwiftFormatUtils;
import java.util.ArrayList;
import java.util.Currency;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class CurrencyResolver {

    /**
     * Returns the list of Currency values (as String) given an MT Field
     *
     * If you want a list of <code>Currency</code>, use <code>currencies</code> instead.
     * A currency component whose value does not have the shape of a currency code, three upper case letters, is
     * skipped; this happens when the same field has another format in some messages, such as field 23 as a free text
     * reference in category 7. Well-formed codes are returned whether or not the JRE or {@code IsoUtils} knows them.
     *
     * @param f the field
     * @return the list of currencies
     * @see #currencies(Field)
     */
    public static List<String> currencyStrings(final Field f) {

        // sanity check
        Objects.requireNonNull(f);

        return ResolverUtils.findWantedType(f.typesPattern(), 'C', f.getComponents()).stream()
                .filter(CurrencyResolver::isAbsentOrCurrencyShape)
                .collect(Collectors.toList());
    }

    /**
     * An absent component is kept, as before; a present one must be three upper case letters. The shape is checked
     * instead of a list of codes, so a code accepted by a custom currency list is not lost.
     */
    private static boolean isAbsentOrCurrencyShape(final String code) {
        if (code == null) {
            return true;
        }
        if (code.length() != 3) {
            return false;
        }
        for (int i = 0; i < 3; i++) {
            final char c = code.charAt(i);
            if (c < 'A' || c > 'Z') {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the list of Currency values (as Currency) given an MT Field.
     *
     * If you want a list of currency strings, use <code>currencyStrings</code> instead.
     * The currency strings are those of {@link #currencyStrings(Field)}; a code the JRE does not know, and therefore
     * cannot be converted into a {@link Currency}, is skipped instead of failing.
     *
     * @param f the field
     * @return the list of currencies
     * @see #currencyStrings(Field)
     */
    public static List<Currency> currencies(final Field f) {

        // sanity check
        Objects.requireNonNull(f);

        final List<Currency> result = new ArrayList<>();
        for (final String code : currencyStrings(f)) {
            try {
                result.add(SwiftFormatUtils.getCurrency(code));
            } catch (IllegalArgumentException e) {
                // well-formed code unknown to the JRE, for example one accepted by a custom currency list
            }
        }
        return result;
    }

    /**
     * Returns the first currency from the given container, or null if none is present.
     *
     * @param o the container to resolve the currency from
     * @return the first currency or null
     */
    public static Currency resolveCurrency(CurrencyContainer o) {
        List<Currency> currencies = o.currencies();
        return currencies != null && !currencies.isEmpty() ? currencies.get(0) : null;
    }

    /**
     * Returns the first currency string from the given container, or null if none is present.
     *
     * @param o the container to resolve the currency from
     * @return the first currency as a string or null
     */
    public static String resolveCurrencyString(CurrencyContainer o) {
        List<String> currencies = o.currencyStrings();
        return currencies != null && !currencies.isEmpty() ? currencies.get(0) : null;
    }

    /**
     * Sets the currency on the given container using the ISO 4217 code derived from the Currency object.
     *
     * @param cc  the container on which to set the currency
     * @param cur the currency to set
     */
    public static void resolveSetCurrency(final CurrencyContainer cc, final Currency cur) {
        resolveSetCurrency(cc, cur.toString());
    }

    /**
     * Sets the currency ISO 4217 code on all currency components of the given container.
     *
     * @param cc  the container on which to set the currency
     * @param cur the ISO 4217 currency code to set
     */
    public static void resolveSetCurrency(final CurrencyContainer cc, final String cur) {

        // sanity check
        if (cc instanceof Field) {

            // find the first currency component
            Field f = (Field) cc;
            List<Integer> positions = ResolverUtils.findWantedTypesPosition(f.typesPattern(), 'C');
            for (Integer position : positions) {
                f.setComponent(position, cur);
            }
        }
    }
}
