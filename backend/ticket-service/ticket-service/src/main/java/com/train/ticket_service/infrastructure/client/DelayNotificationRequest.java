package com.train.ticket_service.infrastructure.client;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DelayNotificationRequest {

    private String trainNumber;
    private Integer delayMinutes;
    private List<String> customerEmails;
}