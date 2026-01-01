package com.synthetic.monitoring.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AlertService {

    private static final Logger log = LoggerFactory.getLogger(AlertService.class);

    public void handleFailure(UUID testId, String reason) {
        // Later: email, slack, webhook
        log.warn("ALERT: Synthetic test failed testId={} reason={}", testId, reason);
    }
}
