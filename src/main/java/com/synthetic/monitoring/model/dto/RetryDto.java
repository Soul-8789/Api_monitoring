package com.synthetic.monitoring.model.dto;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class RetryDto {

    @Min(0)
    private int maxRetries;

    @Min(0)
    private int retryDelaySeconds;
    public int getRetryDelaySeconds() {
        return retryDelaySeconds;
    }
    public int getMaxRetries(){
        return maxRetries;
    }


}
