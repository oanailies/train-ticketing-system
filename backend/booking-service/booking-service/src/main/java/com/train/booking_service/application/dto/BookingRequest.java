package com.train.booking_service.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequest {

    @NotNull
    private Long trainId;

    @NotBlank
    private String trainNumber;

    @NotBlank
    private String customerName;

    @Email
    @NotBlank
    private String customerEmail;

    @NotBlank
    private String departureStation;

    @NotBlank
    private String arrivalStation;

    @NotNull
    @Min(1)
    private Integer ticketCount;

    @NotNull
    @Min(1)
    private Integer trainCapacity;
}