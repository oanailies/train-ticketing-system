package com.train.booking_service.application.dto;

import com.train.booking_service.domain.model.BookingStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class BookingResponse {

    private Long bookingId;

    private Long trainId;

    private String trainNumber;

    private String customerName;

    private String customerEmail;

    private String departureStation;

    private String arrivalStation;

    private Integer ticketCount;

    private BookingStatus status;

    private LocalDateTime bookingDate;

    private String message;
}