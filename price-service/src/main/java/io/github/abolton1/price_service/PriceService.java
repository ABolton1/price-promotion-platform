package io.github.abolton1.price_service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Service
class PriceService {

    public PriceEvent sampleEvent(){
        Instant now = Instant.now();
        return new PriceEvent(
                UUID.randomUUID(),
                "12345",
                new BigDecimal("1.50"),
                "GBP",
                "3-for-2",
                now,
                now.plus(Duration.ofDays(7))
        );
    }
}

