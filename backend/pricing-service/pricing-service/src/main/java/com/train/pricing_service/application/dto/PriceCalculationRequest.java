package com.train.pricing_service.application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PriceCalculationRequest {

    @NotNull
    @Min(1)
    private Double basePrice;

    @NotNull
    @Min(1)
    private Double distanceKm;

    @NotNull
    @Min(1)
    private Integer trainCapacity;

    @NotNull
    @Min(0)
    private Integer bookedSeats;

    @NotNull
    @Min(1)
    private Integer requestedTickets;

    @NotNull
    private Boolean delayed;
}