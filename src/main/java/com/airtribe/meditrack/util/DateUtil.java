package com.airtribe.meditrack.util;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DateUtil {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private DateUtil() {

    }

    public static LocalDateTime parse(String value) {
        return LocalDateTime.parse(value, FORMAT);
    }

    public static String format(LocalDateTime value) {
        return value.format(FORMAT);
    }

}
