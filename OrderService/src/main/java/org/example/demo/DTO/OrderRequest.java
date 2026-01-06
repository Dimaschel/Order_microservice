package org.example.demo.DTO;

import java.math.BigDecimal;

public record OrderRequest(
        Long userId,
        BigDecimal amount
) {}