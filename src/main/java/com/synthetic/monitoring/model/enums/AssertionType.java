package com.synthetic.monitoring.model.enums;

public enum AssertionType {

    STATUS_CODE,      // HTTP status code assertion
    RESPONSE_TIME,    // Response time in ms
    BODY_CONTAINS,    // Response body contains text
    HEADER_EXISTS,    // Response header exists
    JSON_PATH
}
