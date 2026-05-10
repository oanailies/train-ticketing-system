package com.train.pricing_service.infrastructure.web;

import com.train.pricing_service.application.dto.PriceCalculationRequest;
import com.train.pricing_service.application.dto.PriceCalculationResponse;
import com.train.pricing_service.application.service.PricingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pricing")
@RequiredArgsConstructor
public class PricingController {

    private final PricingService pricingService;

    @PostMapping("/calculate")
    public PriceCalculationResponse calculatePrice(
            @Valid @RequestBody PriceCalculationRequest request
    ) {
        return pricingService.calculatePrice(request);
    }
}