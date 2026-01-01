package com.synthetic.monitoring.assertion;

import com.synthetic.monitoring.model.enums.AssertionOperator;

public class ResponseTimeAssertion {

    public static void evaluate(AssertionOperator operator, String expected, long actual) {

        long expectedMs = Long.parseLong(expected);

        boolean result = switch (operator) {
            case LESS_THAN -> actual < expectedMs;
            case GREATER_THAN -> actual > expectedMs;
            case EQUALS -> actual == expectedMs;
            default -> false;
        };

        if (!result) {
            throw new AssertionError(
                    "ResponseTime assertion failed: expected "
                            + operator + " " + expectedMs + "ms but got " + actual + "ms"
            );
        }
    }
}
