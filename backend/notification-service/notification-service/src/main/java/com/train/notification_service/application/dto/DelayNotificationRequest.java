package com.train.notification_service.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class DelayNotificationRequest {

    @NotBlank
    private String trainNumber;

    @NotNull
    private Integer delayMinutes;

    @NotEmpty
    private List<String> customerEmails;
}