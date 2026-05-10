package com.train.ticket_service.infrastructure.client;

import lombok.Data;

@Data
public class BookingResponse {

    private Long bookingId;
    private Long trainId;
    private String trainNumber;
    private String customerName;
    private String customerEmail;
    private String departureStation;
    private String arrivalStation;
    private Integer ticketCount;
}