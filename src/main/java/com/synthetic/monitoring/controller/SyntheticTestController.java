package com.synthetic.monitoring.controller;

import com.synthetic.monitoring.model.dto.SingleHttpTestRequest;
import com.synthetic.monitoring.service.SyntheticTestService;
import org.quartz.SchedulerException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/synthetics")
public class SyntheticTestController {

    private final SyntheticTestService syntheticTestService;

    public SyntheticTestController(SyntheticTestService syntheticTestService) {
        this.syntheticTestService = syntheticTestService;
    }

    /**
     * Create Single HTTP Synthetic Test (Datadog-style)
     */
    @PostMapping("/http")
    public ResponseEntity<Map<String, Object>> createSingleHttpTest(
            @RequestBody SingleHttpTestRequest request) throws Exception {

        UUID testId = syntheticTestService.createSingleHttpTest(request);

        return ResponseEntity.ok(
                Map.of(
                        "testId", testId,
                        "status", "CREATED"
                )
        );
    }

    /**
     * Disable synthetic test
     */
    @PostMapping("/{testId}/disable")
    public ResponseEntity<Map<String, String>> disableTest(
            @PathVariable UUID testId) throws SchedulerException {

        syntheticTestService.disableTest(testId);

        return ResponseEntity.ok(
                Map.of("status", "DISABLED")
        );
    }

    /**
     * Enable synthetic test
     */
    @PostMapping("/{testId}/enable")
    public ResponseEntity<Map<String, String>> enableTest(
            @PathVariable UUID testId) throws SchedulerException {

        syntheticTestService.enableTest(testId);

        return ResponseEntity.ok(
                Map.of("status", "ENABLED")
        );
    }

    /**
     * Delete synthetic test
     */
    @DeleteMapping("/{testId}")
    public ResponseEntity<Map<String, String>> deleteTest(
            @PathVariable UUID testId) throws SchedulerException {

        syntheticTestService.deleteTest(testId);

        return ResponseEntity.ok(
                Map.of("status", "DELETED")
        );
    }
}
