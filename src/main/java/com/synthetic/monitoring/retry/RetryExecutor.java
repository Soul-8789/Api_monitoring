package com.synthetic.monitoring.retry;

import com.synthetic.monitoring.service.ExecutionService;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

@Component
public class RetryExecutor {

    private final ExecutionService executionService;

    public RetryExecutor(ExecutionService executionService) {
        this.executionService = executionService;
    }

    public void executeWithRetry(RetryContext context, Runnable execution) {

        while (true) {
            try {
                context.nextAttempt();
                execution.run();
                return; // SUCCESS → exit

            } catch (Exception ex) {

                if (!context.canRetry()) {
                    throw ex;
                }

                try {
                    TimeUnit.SECONDS.sleep(context.getRetryDelaySeconds());
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Retry interrupted");
                }
            }
        }
    }
}
