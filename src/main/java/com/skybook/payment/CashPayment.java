package com.skybook.payment;
import java.math.BigDecimal;
public class CashPayment implements PaymentStrategy {
    @Override public boolean pay(BigDecimal amount) {
        System.out.println("Simulating CASH payment of Rs. " + amount);
        return amount != null && amount.signum() > 0;
    }
    @Override public String methodName() { return "CASH"; }
}
