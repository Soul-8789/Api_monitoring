package com.synthetic.monitoring.model.dto;

import com.synthetic.monitoring.model.enums.TestStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class ExecutionResultDto {

    private UUID executionId;

    private UUID testId;

    private TestStatus status;

    private long responseTimeMs;

    private Integer httpStatusCode;

    private String errorMessage;

    private LocalDateTime executedAt;
}
