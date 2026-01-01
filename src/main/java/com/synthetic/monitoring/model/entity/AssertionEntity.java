package com.synthetic.monitoring.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "assertion")
@Getter
@Setter
public class AssertionEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID testId;

    @Column(nullable = false)
    private String type; // STATUS_CODE, RESPONSE_TIME, BODY_CONTAINS

    @Column(nullable = false)
    private String operator; // EQUALS, LESS_THAN, CONTAINS

    @Column(nullable = false)
    private String expectedValue;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getTestId() {
        return testId;
    }

    public void setTestId(UUID testId) {
        this.testId = testId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getExpectedValue() {
        return expectedValue;
    }

    public void setExpectedValue(String expectedValue) {
        this.expectedValue = expectedValue;
    }
}
