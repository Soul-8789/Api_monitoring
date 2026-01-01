package com.synthetic.monitoring.log;

import com.synthetic.monitoring.runner.HttpRunnerResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Service
public class SyntheticLogService {

    private final SyntheticLogWriter writer;

    public SyntheticLogService(SyntheticLogWriter writer) {
        this.writer = writer;
    }

    public void logSuccess(
            UUID testId,
            String testType,
            HttpRunnerResponse response,
            Map<String, Object> requestDetails) {

        SyntheticLogEvent event = new SyntheticLogEvent();
        event.setTestId(testId);
        event.setTestType(testType);
        event.setStatus("SUCCESS");
        event.setHttpStatus(response.getStatusCode());
        event.setResponseTimeMs(response.getResponseTimeMs());
        event.setExecutedAt(LocalDateTime.now());
        event.setRequest(requestDetails);
        event.setResponse(Map.of(
                "body", response.getBody()
        ));

        writer.write(event);
    }

    public void logFailure(
            UUID testId,
            String testType,
            String errorMessage,
            Map<String, Object> requestDetails) {

        SyntheticLogEvent event = new SyntheticLogEvent();
        event.setTestId(testId);
        event.setTestType(testType);
        event.setStatus("FAILED");
        event.setExecutedAt(LocalDateTime.now());
        event.setErrorMessage(errorMessage);
        event.setRequest(requestDetails);

        writer.write(event);
    }
}
