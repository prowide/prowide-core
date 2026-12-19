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

import static org.junit.jupiter.api.Assertions.fail;

import com.prowidesoftware.swift.model.Tag;
import java.util.ArrayList;
import java.util.List;

/**
 * Round-trip assertion shared by the field test classes: a value parsed into a field must come back unchanged from
 * {@link Field#getValue()}, whether the field is created from a {@link Tag} or from the plain value.
 */
final class FieldRoundTripAssert {

    private FieldRoundTripAssert() {}

    /**
     * Asserts the round trip for every value; all mismatches are reported together.
     *
     * @param name   the field name, for example "95Q"
     * @param values field values, with "\n" or "\r\n" as line separator (converted to the SWIFT CRLF before parsing)
     */
    static void assertRoundTrip(final String name, final String... values) {
        final List<String> problems = new ArrayList<>();
        for (final String v : values) {
            final String value = v.replace("\r\n", "\n").replace("\n", "\r\n");
            check(problems, "Tag", value, () -> Field.getField(new Tag(name, value)));
            check(problems, "String", value, () -> Field.getField(name, value));
        }
        if (!problems.isEmpty()) {
            fail("field " + name + " does not round-trip:\n" + String.join("\n", problems));
        }
    }

    private static void check(
            final List<String> problems, final String path, final String value, final FieldFactory factory) {
        String result;
        try {
            final Field field = factory.create();
            result = field == null ? "<no field class>" : field.getValue();
        } catch (RuntimeException e) {
            result = "<" + e + ">";
        }
        if (!value.equals(result)) {
            problems.add("  [" + path + "] " + escape(value) + " -> " + escape(result));
        }
    }

    private static String escape(final String s) {
        return s == null ? "<null>" : s.replace("\r", "\\r").replace("\n", "\\n");
    }

    @FunctionalInterface
    private interface FieldFactory {
        Field create();
    }
}
