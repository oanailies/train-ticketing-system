package com.train.ticket_service.application.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
@Builder
public class RouteSearchResponse {

    private String type;

    private List<String> trains;

    private List<String> stations;

    private LocalTime departureTime;

    private LocalTime arrivalTime;

    private String message;
}