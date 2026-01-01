package com.synthetic.monitoring.model.dto;

import com.synthetic.monitoring.model.enums.AssertionOperator;
import com.synthetic.monitoring.model.enums.AssertionType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AssertionDto {

    @NotNull
    private AssertionType type;

    @NotNull
    private AssertionOperator operator;

    @NotBlank
    private String expectedValue;

    public AssertionType getType() {
        return type;
    }

    public void setType(AssertionType type) {
        this.type = type;
    }

    public AssertionOperator getOperator() {
        return operator;
    }

    public void setOperator(AssertionOperator operator) {
        this.operator = operator;
    }

    public String getExpectedValue() {
        return expectedValue;
    }

    public void setExpectedValue(String expectedValue) {
        this.expectedValue = expectedValue;
    }
}
