package org.example;

import java.math.BigDecimal;

public record OrderEvent(
        Long orderId,
        Long userId,
        BigDecimal amount,
        String status
) {}