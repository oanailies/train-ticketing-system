package com.train.ticket_service.application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DelayRequest {

    @NotNull
    @Min(1)
    private Integer delayMinutes;
}