package com.train.notification_service.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingConfirmationRequest {

    @Email
    @NotBlank
    private String customerEmail;

    @NotBlank
    private String customerName;

    @NotNull
    private Long bookingId;

    @NotBlank
    private String trainNumber;

    @NotBlank
    private String departureStation;

    @NotBlank
    private String arrivalStation;

    @NotNull
    private Integer ticketCount;
}