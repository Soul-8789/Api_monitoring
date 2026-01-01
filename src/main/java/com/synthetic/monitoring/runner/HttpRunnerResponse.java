package com.synthetic.monitoring.runner;

public class HttpRunnerResponse {

    private final int statusCode;
    private final String body;
    private final long responseTimeMs;

    public HttpRunnerResponse(int statusCode, String body, long responseTimeMs) {
        this.statusCode = statusCode;
        this.body = body;
        this.responseTimeMs = responseTimeMs;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getBody() {
        return body;
    }

    public long getResponseTimeMs() {
        return responseTimeMs;
    }
}
