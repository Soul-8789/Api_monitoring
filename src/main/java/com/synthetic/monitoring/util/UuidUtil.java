package com.synthetic.monitoring.util;

import java.util.UUID;

public class UuidUtil {

    /**
     * Generate random UUID
     */
    public static UUID randomUUID() {
        return UUID.randomUUID();
    }

    /**
     * Validate UUID string
     */
    public static boolean isValidUUID(String uuidStr) {
        try {
            UUID.fromString(uuidStr);
            return true;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}
