package com.train.booking_service.infrastructure.client;

import com.train.booking_service.application.dto.BookingConfirmationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "notification-service",
        url = "${notification.service.url}"
)
public interface NotificationClient {

    @PostMapping("/notifications/booking-confirmation")
    void sendBookingConfirmation(@RequestBody BookingConfirmationRequest request);
}