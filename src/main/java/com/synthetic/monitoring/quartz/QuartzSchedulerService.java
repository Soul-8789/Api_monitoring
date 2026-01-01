package com.synthetic.monitoring.quartz;

import org.quartz.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class QuartzSchedulerService {

    private final Scheduler scheduler;

    public QuartzSchedulerService(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    public void scheduleHttpTest(UUID testId, int intervalSeconds) throws SchedulerException {

        JobDetail jobDetail = JobBuilder.newJob(SyntheticHttpJob.class)
                .withIdentity(testId.toString(), "HTTP_TESTS")
                .usingJobData(JobDataKeys.TEST_ID, testId.toString())
                .storeDurably()
                .build();

        Trigger trigger = TriggerBuilder.newTrigger()
                .withIdentity(testId.toString(), "HTTP_TEST_TRIGGERS")
                .startNow()
                .withSchedule(SimpleScheduleBuilder.simpleSchedule()
                        .withIntervalInSeconds(intervalSeconds)
                        .repeatForever())
                .build();

        if (scheduler.checkExists(jobDetail.getKey())) {
            scheduler.deleteJob(jobDetail.getKey());
        }

        scheduler.scheduleJob(jobDetail, trigger);
    }

    public void pauseTest(UUID testId) throws SchedulerException {
        scheduler.pauseJob(JobKey.jobKey(testId.toString(), "HTTP_TESTS"));
    }

    public void resumeTest(UUID testId) throws SchedulerException {
        scheduler.resumeJob(JobKey.jobKey(testId.toString(), "HTTP_TESTS"));
    }

    public void deleteTest(UUID testId) throws SchedulerException {
        scheduler.deleteJob(JobKey.jobKey(testId.toString(), "HTTP_TESTS"));
    }
}
