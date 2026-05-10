package com.train.ticket_service.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StationRequest {

    @NotBlank
    private String name;
}