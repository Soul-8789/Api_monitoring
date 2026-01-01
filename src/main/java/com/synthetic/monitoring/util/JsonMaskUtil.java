package com.synthetic.monitoring.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class JsonMaskUtil {

    private static final String MASK = "*****";

    /**
     * Mask sensitive fields like Authorization
     */
    public static Map<String, String> maskAuthHeaders(Map<String, String> headers) {
        if (headers.containsKey("Authorization")) {
            headers.put("Authorization", MASK);
        }
        return headers;
    }

    /**
     * Convert object to JSON string safely
     */
    public static String toJson(Object obj, ObjectMapper mapper) {
        try {
            return mapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            return "{}";
        }
    }
}
