package com.skybook.service;
import com.skybook.exception.PaymentFailedException;
import com.skybook.model.Payment;
import com.skybook.enums.PaymentStatus;
import com.skybook.payment.PaymentStrategy;
import com.skybook.repository.PaymentRepository;
import com.skybook.util.IdGenerator;
import java.math.BigDecimal;
public class PaymentService {
    private final PaymentRepository payments;
    public PaymentService(PaymentRepository payments) { this.payments = payments; }
    public Payment process(String pnr, BigDecimal amount, PaymentStrategy strategy) {
        boolean ok = strategy.pay(amount);
        Payment payment = new Payment(IdGenerator.next("TXN"), pnr, amount, strategy.methodName(),
                ok ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        payments.save(payment);
        if (!ok) throw new PaymentFailedException("Payment failed for " + pnr);
        return payment;
    }
}
