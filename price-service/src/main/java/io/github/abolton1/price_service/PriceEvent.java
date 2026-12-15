package io.github.abolton1.price_service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;


public record PriceEvent (
        UUID eventID,
        String productID,
        BigDecimal price,
        String currency,
        String promotion,
        Instant validFrom,
        Instant validTo

) {}
