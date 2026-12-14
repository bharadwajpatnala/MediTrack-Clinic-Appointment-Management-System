package com.airtribe.meditrack.util;

public final class Validator {

    private Validator() {

    }

    public static void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty())
            throw new IllegalArgumentException(field + " cannot be empty");
    }
}
