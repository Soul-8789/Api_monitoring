package com.synthetic.monitoring.retry;

import com.synthetic.monitoring.service.ExecutionService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RetryAwareExecutionService {

    private final RetryPolicyService retryPolicyService;
    private final RetryExecutor retryExecutor;
    private final ExecutionService executionService;

    public RetryAwareExecutionService(
            RetryPolicyService retryPolicyService,
            RetryExecutor retryExecutor,
            ExecutionService executionService) {

        this.retryPolicyService = retryPolicyService;
        this.retryExecutor = retryExecutor;
        this.executionService = executionService;
    }

    public void executeSingleHttp(UUID testId) {

        RetryContext context = retryPolicyService.load(testId);

        retryExecutor.executeWithRetry(
                context,
                () -> executionService.executeSingleHttpTest(testId)
        );
    }
}
