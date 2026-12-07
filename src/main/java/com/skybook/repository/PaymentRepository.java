package com.skybook.repository;
import com.skybook.model.Payment;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
public class PaymentRepository {
    private final List<Payment> payments = new CopyOnWriteArrayList<>();
    public void save(Payment payment) { payments.add(payment); }
    public List<Payment> findAll() { return List.copyOf(payments); }
}
