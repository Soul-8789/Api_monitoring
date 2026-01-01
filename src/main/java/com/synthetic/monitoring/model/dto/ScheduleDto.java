package com.synthetic.monitoring.model.dto;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class ScheduleDto {

    @Min(30)
    private int intervalSeconds; // minimum 30 seconds
    public int getIntervalSeconds() {
        return intervalSeconds;
    }

}
