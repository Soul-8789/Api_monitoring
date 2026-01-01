package com.synthetic.monitoring.controller;

import com.synthetic.monitoring.model.entity.ExecutionResultEntity;
import com.synthetic.monitoring.repository.ExecutionResultRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/executions")
public class ExecutionController {

    private final ExecutionResultRepository executionResultRepository;

    public ExecutionController(ExecutionResultRepository executionResultRepository) {
        this.executionResultRepository = executionResultRepository;
    }

    /**
     * Get last 10 executions for a test
     */
    @GetMapping("/{testId}")
    public List<ExecutionResultEntity> getExecutionHistory(
            @PathVariable UUID testId) {

        return executionResultRepository
                .findTop10ByTestIdOrderByExecutedAtDesc(testId);
    }
}
