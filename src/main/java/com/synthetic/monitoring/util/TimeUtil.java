package com.synthetic.monitoring.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimeUtil {

    private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_DATE_TIME;

    /**
     * Get current timestamp in ISO format
     */
    public static String nowIso() {
        return LocalDateTime.now().format(ISO_FORMATTER);
    }

    /**
     * Format given LocalDateTime in ISO
     */
    public static String formatIso(LocalDateTime time) {
        return time.format(ISO_FORMATTER);
    }
}
