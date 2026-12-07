package com.skybook.service;
import java.math.BigDecimal;
public class BaggageService {
    private static final BigDecimal FREE_ALLOWANCE_KG = new BigDecimal("15");
    private static final BigDecimal PRICE_PER_EXTRA_KG = new BigDecimal("250");
    public BigDecimal calculateExcessFee(BigDecimal weightKg) {
        if (weightKg == null || weightKg.signum() < 0) throw new IllegalArgumentException("Invalid baggage weight");
        BigDecimal excess = weightKg.subtract(FREE_ALLOWANCE_KG).max(BigDecimal.ZERO);
        return excess.multiply(PRICE_PER_EXTRA_KG);
    }
}
