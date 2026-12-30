package com.hcl.books;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class EmailMasker {
    private static final Pattern EMAIL = Pattern.compile("(?i)([A-Z0-9._%+-])[A-Z0-9._%+-]*(@[A-Z0-9.-]+\\.[A-Z]{2,})");
    private EmailMasker() {}

    public static String mask(String value) {
        if (value == null) return null;
        Matcher matcher = EMAIL.matcher(value);
        return matcher.replaceAll("$1***$2");
    }
}