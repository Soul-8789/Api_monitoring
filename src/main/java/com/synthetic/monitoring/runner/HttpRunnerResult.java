package com.synthetic.monitoring.runner;

import java.util.Map;

/**
 * Wrapper for response + structured request info
 */
public class HttpRunnerResult {

    private final HttpRunnerResponse response;
    private final Map<String, Object> requestInfo;

    public HttpRunnerResult(HttpRunnerResponse response, Map<String, Object> requestInfo) {
        this.response = response;
        this.requestInfo = requestInfo;
    }

    public HttpRunnerResponse getResponse() {
        return response;
    }

    public Map<String, Object> getRequestInfo() {
        return requestInfo;
    }
}
