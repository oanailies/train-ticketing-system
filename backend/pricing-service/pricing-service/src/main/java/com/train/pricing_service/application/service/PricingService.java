package com.train.pricing_service.application.service;

import com.train.pricing_service.application.dto.PriceCalculationRequest;
import com.train.pricing_service.application.dto.PriceCalculationResponse;
import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public PriceCalculationResponse calculatePrice(PriceCalculationRequest request) {
        double price = request.getBasePrice();

        price += request.getDistanceKm() * 0.10;

        double occupancyRate =
                (double) request.getBookedSeats() / request.getTrainCapacity();

        String reason;

        if (occupancyRate >= 0.8) {
            price *= 1.30;
            reason = "High demand price adjustment applied because occupancy is above 80%.";
        } else if (occupancyRate >= 0.5) {
            price *= 1.15;
            reason = "Medium demand price adjustment applied because occupancy is above 50%.";
        } else {
            reason = "Standard price applied because train occupancy is low.";
        }

        if (request.getDelayed()) {
            price *= 0.80;
            reason += " Delay discount applied.";
        }

        double finalPrice = Math.round(price * 100.0) / 100.0;

        return PriceCalculationResponse.builder()
                .recommendedPrice(finalPrice)
                .currency("RON")
                .reason(reason)
                .build();
    }
}