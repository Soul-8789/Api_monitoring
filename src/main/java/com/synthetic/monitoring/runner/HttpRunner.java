package com.synthetic.monitoring.runner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.synthetic.monitoring.model.entity.HttpRequestEntity;
import com.synthetic.monitoring.repository.HttpRequestRepository;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
public class HttpRunner {

    private final HttpClientExecutor httpClientExecutor;
    private final HttpRequestRepository httpRequestRepository;
    private final ObjectMapper objectMapper;

    public HttpRunner(
            HttpClientExecutor httpClientExecutor,
            HttpRequestRepository httpRequestRepository,
            ObjectMapper objectMapper) {

        this.httpClientExecutor = httpClientExecutor;
        this.httpRequestRepository = httpRequestRepository;
        this.objectMapper = objectMapper;
    }

    /**
     * Execute single HTTP request and return response
     * Also returns structured request info for logging
     */
    public HttpRunnerResult execute(UUID testId) throws Exception {

        HttpRequestEntity entity = httpRequestRepository
                .findById(testId)
                .orElseThrow(() -> new IllegalStateException("HTTP request not found for testId=" + testId));

        // Deserialize headers & query params
        Map<String, String> headers = objectMapper.readValue(
                entity.getHeaders(),
                new TypeReference<>() {}
        );

        Map<String, String> queryParams = objectMapper.readValue(
                entity.getQueryParams(),
                new TypeReference<>() {}
        );

        AuthConfig authConfig = AuthConfig.from(entity.getAuthType(), entity.getAuthConfig());

        // Mask sensitive auth headers for logging
        Map<String, String> headersForLog = new HashMap<>(headers);
        if (authConfig.getType() != null) {
            headersForLog.put("Authorization", "*****");
        }

        // Build structured request info for logging
        Map<String, Object> requestInfo = new HashMap<>();
        requestInfo.put("method", entity.getMethod());
        requestInfo.put("url", entity.getUrl());
        requestInfo.put("headers", headersForLog);
        requestInfo.put("queryParams", queryParams);
        requestInfo.put("body", entity.getBody());
        requestInfo.put("authType", authConfig.getType() != null ? authConfig.getType().name() : "NONE");

        // Execute HTTP
        HttpRunnerResponse response = httpClientExecutor.execute(
                entity.getMethod(),
                entity.getUrl(),
                headers,
                queryParams,
                entity.getBody(),
                authConfig
        );

        return new HttpRunnerResult(response, requestInfo);
    }
}

