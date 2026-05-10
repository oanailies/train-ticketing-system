package com.train.booking_service.infrastructure.web;

import com.train.booking_service.application.dto.BookingRequest;
import com.train.booking_service.application.dto.BookingResponse;
import com.train.booking_service.application.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public BookingResponse createBooking(@Valid @RequestBody BookingRequest request) {
        return bookingService.createBooking(request);
    }

    @GetMapping("/train/{trainId}")
    public List<BookingResponse> getBookingsByTrain(@PathVariable Long trainId) {
        return bookingService.getBookingsByTrain(trainId);
    }
}