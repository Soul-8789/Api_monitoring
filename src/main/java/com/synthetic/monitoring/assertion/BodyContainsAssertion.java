package com.synthetic.monitoring.assertion;

import com.synthetic.monitoring.model.enums.AssertionOperator;

public class BodyContainsAssertion {

    public static void evaluate(AssertionOperator operator, String expected, String body) {

        boolean contains = body != null && body.contains(expected);

        boolean result = switch (operator) {
            case CONTAINS -> contains;
            case NOT_CONTAINS -> !contains;
            default -> false;
        };

        if (!result) {
            throw new AssertionError(
                    "Body assertion failed: expected body "
                            + operator + " [" + expected + "]"
            );
        }
    }
}
