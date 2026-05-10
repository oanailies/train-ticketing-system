package com.train.booking_service.application.service;

import com.train.booking_service.application.dto.BookingConfirmationRequest;
import com.train.booking_service.application.dto.BookingRequest;
import com.train.booking_service.application.dto.BookingResponse;
import com.train.booking_service.domain.model.Booking;
import com.train.booking_service.domain.model.BookingStatus;
import com.train.booking_service.domain.repository.BookingRepository;
import com.train.booking_service.infrastructure.client.NotificationClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final NotificationClient notificationClient;

    public BookingResponse createBooking(BookingRequest request) {
        int alreadyBookedSeats = bookingRepository
                .findByTrainIdAndStatus(request.getTrainId(), BookingStatus.CONFIRMED)
                .stream()
                .mapToInt(Booking::getTicketCount)
                .sum();

        int remainingSeats = request.getTrainCapacity() - alreadyBookedSeats;

        if (request.getTicketCount() > remainingSeats) {
            return BookingResponse.builder()
                    .bookingId(null)
                    .trainId(request.getTrainId())
                    .trainNumber(request.getTrainNumber())
                    .customerName(request.getCustomerName())
                    .customerEmail(request.getCustomerEmail())
                    .departureStation(request.getDepartureStation())
                    .arrivalStation(request.getArrivalStation())
                    .ticketCount(request.getTicketCount())
                    .status(null)
                    .bookingDate(null)
                    .message("Booking failed. Only " + remainingSeats + " seats are available for this train.")
                    .build();
        }

        Booking booking = Booking.builder()
                .trainId(request.getTrainId())
                .trainNumber(request.getTrainNumber())
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .departureStation(request.getDepartureStation())
                .arrivalStation(request.getArrivalStation())
                .ticketCount(request.getTicketCount())
                .bookingDate(LocalDateTime.now())
                .status(BookingStatus.CONFIRMED)
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        notificationClient.sendBookingConfirmation(
                BookingConfirmationRequest.builder()
                        .customerEmail(savedBooking.getCustomerEmail())
                        .customerName(savedBooking.getCustomerName())
                        .bookingId(savedBooking.getId())
                        .trainNumber(savedBooking.getTrainNumber())
                        .departureStation(savedBooking.getDepartureStation())
                        .arrivalStation(savedBooking.getArrivalStation())
                        .ticketCount(savedBooking.getTicketCount())
                        .build()
        );

        return mapToResponse(savedBooking, "Booking confirmed successfully.");
    }

    public List<BookingResponse> getBookingsByTrain(Long trainId) {
        return bookingRepository.findByTrainId(trainId)
                .stream()
                .map(booking -> mapToResponse(booking, "Booking found."))
                .toList();
    }

    private BookingResponse mapToResponse(Booking booking, String message) {
        return BookingResponse.builder()
                .bookingId(booking.getId())
                .trainId(booking.getTrainId())
                .trainNumber(booking.getTrainNumber())
                .customerName(booking.getCustomerName())
                .customerEmail(booking.getCustomerEmail())
                .departureStation(booking.getDepartureStation())
                .arrivalStation(booking.getArrivalStation())
                .ticketCount(booking.getTicketCount())
                .status(booking.getStatus())
                .bookingDate(booking.getBookingDate())
                .message(message)
                .build();
    }
}