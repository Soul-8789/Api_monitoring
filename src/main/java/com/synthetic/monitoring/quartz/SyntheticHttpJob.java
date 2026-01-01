package com.synthetic.monitoring.quartz;

import com.synthetic.monitoring.retry.RetryAwareExecutionService;
import org.quartz.*;
import org.quartz.DisallowConcurrentExecution;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@DisallowConcurrentExecution
public class SyntheticHttpJob implements Job {

    private static final Logger log = LoggerFactory.getLogger(SyntheticHttpJob.class);

    private final RetryAwareExecutionService retryAwareExecutionService;

    public SyntheticHttpJob(RetryAwareExecutionService retryAwareExecutionService) {
        this.retryAwareExecutionService = retryAwareExecutionService;
    }

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {

        String testIdStr = context.getMergedJobDataMap()
                .getString(JobDataKeys.TEST_ID);

        UUID testId = UUID.fromString(testIdStr);

        try {
            retryAwareExecutionService.executeSingleHttp(testId);
        } catch (Exception ex) {
            log.error("Synthetic execution failed AFTER RETRIES for testId={}", testId, ex);
            throw new JobExecutionException(ex);
        }
    }
}
