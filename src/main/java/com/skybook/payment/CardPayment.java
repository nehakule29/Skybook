package com.skybook.payment;
import java.math.BigDecimal;
public class CardPayment implements PaymentStrategy {
    @Override public boolean pay(BigDecimal amount) {
        System.out.println("Simulating CARD payment of Rs. " + amount);
        return amount != null && amount.signum() > 0;
    }
    @Override public String methodName() { return "CARD"; }
}
