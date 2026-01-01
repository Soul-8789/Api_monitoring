package com.synthetic.monitoring.assertion;

import com.synthetic.monitoring.model.enums.AssertionType;
import com.synthetic.monitoring.model.enums.AssertionOperator;
import com.synthetic.monitoring.runner.HttpRunnerResponse;
import org.springframework.stereotype.Component;

@Component
public class AssertionEvaluator {

    public void evaluate(
            AssertionType type,
            AssertionOperator operator,
            String expected,
            HttpRunnerResponse response) {

        switch (type) {
            case STATUS_CODE ->
                    StatusCodeAssertion.evaluate(operator, expected, response.getStatusCode());

            case RESPONSE_TIME ->
                    ResponseTimeAssertion.evaluate(operator, expected, response.getResponseTimeMs());

            case BODY_CONTAINS ->
                    BodyContainsAssertion.evaluate(operator, expected, response.getBody());

            case JSON_PATH ->
                    JsonPathAssertion.evaluate(operator, expected, response.getBody());

            default ->
                    throw new IllegalArgumentException("Unsupported assertion type: " + type);
        }
    }
}
