package com.synthetic.monitoring.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class SingleHttpTestRequest {

    @NotBlank
    private String name;

    @NotNull
    @Valid
    private HttpRequestDto request;

    @NotNull
    @Valid
    private List<AssertionDto> assertions;

    @NotNull
    @Valid
    private ScheduleDto schedule;

    @NotNull
    @Valid
    private RetryDto retry;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public HttpRequestDto getRequest() {
        return request;
    }

    public void setRequest(HttpRequestDto request) {
        this.request = request;
    }

    public List<AssertionDto> getAssertions() {
        return assertions;
    }

    public void setAssertions(List<AssertionDto> assertions) {
        this.assertions = assertions;
    }

    public ScheduleDto getSchedule() {
        return schedule;
    }

    public void setSchedule(ScheduleDto schedule) {
        this.schedule = schedule;
    }

    public RetryDto getRetry() {
        return retry;
    }

    public void setRetry(RetryDto retry) {
        this.retry = retry;
    }
}
