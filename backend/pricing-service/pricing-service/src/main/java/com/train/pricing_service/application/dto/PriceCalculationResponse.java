package com.train.pricing_service.application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PriceCalculationResponse {

    private Double recommendedPrice;
    private String currency;
    private String reason;
}