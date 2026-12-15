package io.github.abolton1.price_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PriceController {


    private final PriceService priceService;

    public PriceController(PriceService priceService) {
        this.priceService = priceService;
    }

    @GetMapping("/price-events/sample")
    public PriceEvent sample() {
        return priceService.sampleEvent();
    }
}
