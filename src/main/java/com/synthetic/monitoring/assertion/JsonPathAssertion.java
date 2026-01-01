package com.synthetic.monitoring.assertion;

import com.jayway.jsonpath.JsonPath;
import com.synthetic.monitoring.model.enums.AssertionOperator;

public class JsonPathAssertion {

    public static void evaluate(AssertionOperator operator, String expected, String body) {

        try {
            Object actual = JsonPath.read(body, expected);

            if (actual == null) {
                throw new AssertionError("JSONPath returned null for path " + expected);
            }

        } catch (Exception ex) {
            throw new AssertionError(
                    "JSONPath assertion failed for path " + expected + " error=" + ex.getMessage()
            );
        }
    }
}
