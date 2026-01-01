package com.synthetic.monitoring.retry;

import com.synthetic.monitoring.model.entity.RetryPolicyEntity;
import com.synthetic.monitoring.repository.RetryPolicyRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RetryPolicyService {

    private final RetryPolicyRepository retryPolicyRepository;

    public RetryPolicyService(RetryPolicyRepository retryPolicyRepository) {
        this.retryPolicyRepository = retryPolicyRepository;
    }

    public RetryContext load(UUID testId) {

        RetryPolicyEntity entity = retryPolicyRepository
                .findById(testId)
                .orElseThrow(() -> new IllegalStateException("Retry policy not found for testId=" + testId));

        return new RetryContext(
                testId,
                entity.getMaxRetries(),
                entity.getRetryDelaySeconds()
        );
    }
}
