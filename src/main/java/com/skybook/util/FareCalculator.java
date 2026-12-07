package com.skybook.util;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class FareCalculator {
    public BigDecimal calculate(BigDecimal baseFare) {
        BigDecimal tax = baseFare.multiply(new BigDecimal("0.05"));
        return baseFare.add(tax).setScale(2, RoundingMode.HALF_UP);
    }
}
