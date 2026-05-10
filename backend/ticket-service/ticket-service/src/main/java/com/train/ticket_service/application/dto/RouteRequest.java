package com.train.ticket_service.application.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class RouteRequest {

    @NotNull
    private Long trainId;

    @NotEmpty
    private List<ScheduleStopRequest> stops;
}