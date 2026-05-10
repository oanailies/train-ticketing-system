package com.train.ticket_service.infrastructure.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "booking-service",
        url = "${booking.service.url}"
)
public interface BookingClient {

    @GetMapping("/bookings/train/{trainId}")
    List<BookingResponse> getBookingsByTrain(@PathVariable Long trainId);
}