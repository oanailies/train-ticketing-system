package com.train.notification_service.application.service;

import com.train.notification_service.application.dto.BookingConfirmationRequest;
import com.train.notification_service.application.dto.DelayNotificationRequest;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendBookingConfirmation(BookingConfirmationRequest request) {
        System.out.println("====================================");
        System.out.println("BOOKING CONFIRMATION EMAIL");
        System.out.println("To: " + request.getCustomerEmail());
        System.out.println("Hello " + request.getCustomerName() + ",");
        System.out.println("Your booking has been confirmed.");
        System.out.println("Booking ID: " + request.getBookingId());
        System.out.println("Train: " + request.getTrainNumber());
        System.out.println("Route: " + request.getDepartureStation() + " -> " + request.getArrivalStation());
        System.out.println("Tickets: " + request.getTicketCount());
        System.out.println("====================================");
    }

    public void sendDelayNotification(DelayNotificationRequest request) {
        for (String email : request.getCustomerEmails()) {
            System.out.println("====================================");
            System.out.println("TRAIN DELAY NOTIFICATION EMAIL");
            System.out.println("To: " + email);
            System.out.println("Train " + request.getTrainNumber() + " has a delay of "
                    + request.getDelayMinutes() + " minutes.");
            System.out.println("We apologize for the inconvenience.");
            System.out.println("====================================");
        }
    }
}