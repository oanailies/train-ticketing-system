package com.train.ticket_service.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalTime;

@Data
public class ScheduleStopRequest {

    @NotBlank
    private String stationName;

    @NotNull
    private Integer stopOrder;

    @NotNull
    private LocalTime arrivalTime;

    @NotNull
    private LocalTime departureTime;
}