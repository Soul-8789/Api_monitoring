package com.synthetic.monitoring.assertion;

import com.synthetic.monitoring.model.enums.AssertionOperator;

public class StatusCodeAssertion {

    public static void evaluate(AssertionOperator operator, String expected, int actual) {
        int expectedCode = Integer.parseInt(expected);

        boolean result = switch (operator) {
            case EQUALS -> actual == expectedCode;
            case NOT_EQUALS -> actual != expectedCode;
            case GREATER_THAN -> actual > expectedCode;
            case LESS_THAN -> actual < expectedCode;
            default -> false;

        };

        if (!result) {
            throw new AssertionError(
                    "StatusCode assertion failed: expected "
                            + operator + " " + expectedCode + " but got " + actual
            );
        }
    }
}
