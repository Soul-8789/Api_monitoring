package com.synthetic.monitoring.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.synthetic.monitoring.model.dto.SingleHttpTestRequest;
import com.synthetic.monitoring.model.entity.*;
import com.synthetic.monitoring.model.enums.TestType;
import com.synthetic.monitoring.quartz.QuartzSchedulerService;
import com.synthetic.monitoring.repository.*;
import org.quartz.SchedulerException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class SyntheticTestService {

    private final SyntheticTestRepository testRepository;
    private final HttpRequestRepository httpRequestRepository;
    private final AssertionRepository assertionRepository;
    private final ScheduleRepository scheduleRepository;
    private final RetryPolicyRepository retryPolicyRepository;
    private final QuartzSchedulerService quartzSchedulerService;
    private final ObjectMapper objectMapper;

    public SyntheticTestService(
            SyntheticTestRepository testRepository,
            HttpRequestRepository httpRequestRepository,
            AssertionRepository assertionRepository,
            ScheduleRepository scheduleRepository,
            RetryPolicyRepository retryPolicyRepository,
            QuartzSchedulerService quartzSchedulerService,
            ObjectMapper objectMapper) {

        this.testRepository = testRepository;
        this.httpRequestRepository = httpRequestRepository;
        this.assertionRepository = assertionRepository;
        this.scheduleRepository = scheduleRepository;
        this.retryPolicyRepository = retryPolicyRepository;
        this.quartzSchedulerService = quartzSchedulerService;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public UUID createSingleHttpTest(SingleHttpTestRequest request) throws Exception {

        UUID testId = UUID.randomUUID();

        // ---- synthetic_test
        SyntheticTestEntity test = new SyntheticTestEntity();
        test.setId(testId);
        test.setName(request.getName());
        test.setType(TestType.SINGLE_HTTP.name());
        test.setEnabled(true);
        test.setCreatedAt(LocalDateTime.now());
        test.setUpdatedAt(LocalDateTime.now());
        testRepository.save(test);

        // ---- http_request
        HttpRequestEntity http = new HttpRequestEntity();
        http.setTestId(testId);
        http.setMethod(request.getRequest().getMethod().name());
        http.setUrl(request.getRequest().getUrl());
        http.setHeaders(objectMapper.writeValueAsString(request.getRequest().getHeaders()));
        http.setQueryParams(objectMapper.writeValueAsString(request.getRequest().getQueryParams()));
        http.setBody(request.getRequest().getBody());
        http.setAuthType(request.getRequest().getAuthType().name());
        http.setAuthConfig(objectMapper.writeValueAsString(request.getRequest().getAuthConfig()));
        httpRequestRepository.save(http);

        // ---- assertions
        request.getAssertions().forEach(a -> {
            AssertionEntity entity = new AssertionEntity();
            entity.setId(UUID.randomUUID());
            entity.setTestId(testId);
            entity.setType(a.getType().name());
            entity.setOperator(a.getOperator().name());
            entity.setExpectedValue(a.getExpectedValue());
            assertionRepository.save(entity);
        });

        // ---- schedule
        ScheduleEntity schedule = new ScheduleEntity();
        schedule.setTestId(testId);
        schedule.setIntervalSeconds(request.getSchedule().getIntervalSeconds());
        scheduleRepository.save(schedule);

        // ---- retry
        RetryPolicyEntity retry = new RetryPolicyEntity();
        retry.setTestId(testId);
        retry.setMaxRetries(request.getRetry().getMaxRetries());
        retry.setRetryDelaySeconds(request.getRetry().getRetryDelaySeconds());
        retryPolicyRepository.save(retry);

        // ---- quartz scheduling
        quartzSchedulerService.scheduleHttpTest(
                testId,
                request.getSchedule().getIntervalSeconds()
        );

        return testId;
    }

    public void disableTest(UUID testId) throws SchedulerException {
        quartzSchedulerService.pauseTest(testId);
    }

    public void enableTest(UUID testId) throws SchedulerException {
        quartzSchedulerService.resumeTest(testId);
    }

    public void deleteTest(UUID testId) throws SchedulerException {
        quartzSchedulerService.deleteTest(testId);
    }
}
