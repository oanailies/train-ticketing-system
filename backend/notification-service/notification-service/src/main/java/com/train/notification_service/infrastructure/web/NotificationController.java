package com.train.notification_service.infrastructure.web;

import com.train.notification_service.application.dto.BookingConfirmationRequest;
import com.train.notification_service.application.dto.DelayNotificationRequest;
import com.train.notification_service.application.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/booking-confirmation")
    public Map<String, String> sendBookingConfirmation(
            @Valid @RequestBody BookingConfirmationRequest request
    ) {
        notificationService.sendBookingConfirmation(request);
        return Map.of("message", "Booking confirmation email sent successfully.");
    }

    @PostMapping("/delay")
    public Map<String, String> sendDelayNotification(
            @Valid @RequestBody DelayNotificationRequest request
    ) {
        notificationService.sendDelayNotification(request);
        return Map.of("message", "Delay notification emails sent successfully.");
    }
}