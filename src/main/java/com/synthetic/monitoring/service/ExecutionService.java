package com.synthetic.monitoring.service;

import com.synthetic.monitoring.log.SyntheticLogService;
import com.synthetic.monitoring.model.entity.ExecutionResultEntity;
import com.synthetic.monitoring.model.enums.TestStatus;
import com.synthetic.monitoring.repository.ExecutionResultRepository;
import com.synthetic.monitoring.runner.HttpRunner;
import com.synthetic.monitoring.runner.HttpRunnerResult;
import com.synthetic.monitoring.util.UuidUtil;
import com.synthetic.monitoring.runner.HttpRunnerResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.Map;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ExecutionService {

    private static final Logger log = LoggerFactory.getLogger(ExecutionService.class);

    private final HttpRunner httpRunner;
    private final AssertionService assertionService;
    private final AlertService alertService;
    private final ExecutionResultRepository executionResultRepository;
    private final SyntheticLogService logService;

    public ExecutionService(
            HttpRunner httpRunner,
            AssertionService assertionService,
            AlertService alertService,
            ExecutionResultRepository executionResultRepository,
            SyntheticLogService logService) {

        this.httpRunner = httpRunner;
        this.assertionService = assertionService;
        this.alertService = alertService;
        this.executionResultRepository = executionResultRepository;
        this.logService = logService;
    }

    /**
     * Execute a single HTTP synthetic test
     */
    public void executeSingleHttpTest(UUID testId) {

        long start = System.currentTimeMillis();
        UUID id = UuidUtil.randomUUID();

        ExecutionResultEntity result = new ExecutionResultEntity();
        result.setId(id);
        result.setTestId(testId);
        result.setExecutedAt(LocalDateTime.now());

        try {
            // Execute HTTP and get structured request info
            HttpRunnerResult runnerResult = httpRunner.execute(testId);
            HttpRunnerResponse response = runnerResult.getResponse();

            // Evaluate assertions
            assertionService.evaluate(testId, response);

            // Save execution result
            result.setStatus(TestStatus.SUCCESS.name());
            result.setHttpStatusCode(response.getStatusCode());
            result.setResponseTimeMs(System.currentTimeMillis() - start);

            // Log structured JSON
            logService.logSuccess(
                    testId,
                    "SINGLE_HTTP",
                    response,
                    runnerResult.getRequestInfo()
            );

            log.info("Synthetic test SUCCESS testId={}", testId);

        } catch (Exception ex) {

            result.setStatus(TestStatus.FAILED.name());
            result.setErrorMessage(ex.getMessage());
            result.setResponseTimeMs(System.currentTimeMillis() - start);

            // Trigger alert
            alertService.handleFailure(testId, ex.getMessage());

            // Log structured failure
            logService.logFailure(
                    testId,
                    "SINGLE_HTTP",
                    ex.getMessage(),
                    Map.of("testId", testId.toString())
            );

            log.error("Synthetic test FAILED testId={} error={}", testId, ex.getMessage());
        }

        // Persist execution result
        executionResultRepository.save(result);
    }
}
