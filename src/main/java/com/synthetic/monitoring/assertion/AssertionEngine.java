package com.synthetic.monitoring.assertion;

import com.synthetic.monitoring.model.entity.AssertionEntity;
import com.synthetic.monitoring.model.enums.AssertionType;
import com.synthetic.monitoring.model.enums.AssertionOperator;
import com.synthetic.monitoring.runner.HttpRunnerResponse;
import com.synthetic.monitoring.repository.AssertionRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class AssertionEngine {

    private final AssertionRepository assertionRepository;
    private final AssertionEvaluator assertionEvaluator;

    public AssertionEngine(
            AssertionRepository assertionRepository,
            AssertionEvaluator assertionEvaluator) {

        this.assertionRepository = assertionRepository;
        this.assertionEvaluator = assertionEvaluator;
    }

    public void evaluate(UUID testId, HttpRunnerResponse response) {

        List<AssertionEntity> assertions = assertionRepository.findByTestId(testId);

        for (AssertionEntity assertion : assertions) {
            assertionEvaluator.evaluate(
                    AssertionType.valueOf(assertion.getType()),
                    AssertionOperator.valueOf(assertion.getOperator()),
                    assertion.getExpectedValue(),
                    response
            );
        }
    }
}
