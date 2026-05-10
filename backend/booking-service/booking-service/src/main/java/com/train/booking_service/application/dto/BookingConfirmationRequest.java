package com.train.booking_service.application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingConfirmationRequest {

    private String customerEmail;
    private String customerName;
    private Long bookingId;
    private String trainNumber;
    private String departureStation;
    private String arrivalStation;
    private Integer ticketCount;
}