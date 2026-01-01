package com.synthetic.monitoring.retry;

import java.util.UUID;

public class RetryContext {

    private final UUID testId;
    private final int maxRetries;
    private final int retryDelaySeconds;

    private int attempt = 0;

    public RetryContext(UUID testId, int maxRetries, int retryDelaySeconds) {
        this.testId = testId;
        this.maxRetries = maxRetries;
        this.retryDelaySeconds = retryDelaySeconds;
    }

    public boolean canRetry() {
        return attempt < maxRetries;
    }

    public void nextAttempt() {
        attempt++;
    }

    public int getAttempt() {
        return attempt;
    }

    public int getRetryDelaySeconds() {
        return retryDelaySeconds;
    }

    public UUID getTestId() {
        return testId;
    }
}
