package com.synthetic.monitoring.service;

import com.synthetic.monitoring.assertion.AssertionEngine;
import com.synthetic.monitoring.runner.HttpRunnerResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AssertionService {

    private final AssertionEngine assertionEngine;

    public AssertionService(AssertionEngine assertionEngine) {
        this.assertionEngine = assertionEngine;
    }

    public void evaluate(UUID testId, HttpRunnerResponse response) {
        assertionEngine.evaluate(testId, response);
    }
}
