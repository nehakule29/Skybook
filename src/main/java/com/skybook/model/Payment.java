package com.skybook.model;
import com.skybook.enums.PaymentStatus;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String transactionId;
    private final String pnr;
    private final BigDecimal amount;
    private final String method;
    private final LocalDateTime timestamp;
    private PaymentStatus status;
    public Payment(String transactionId, String pnr, BigDecimal amount, String method, PaymentStatus status) {
        this.transactionId=transactionId; this.pnr=pnr; this.amount=amount; this.method=method;
        this.status=status; this.timestamp=LocalDateTime.now();
    }
    public String getTransactionId() { return transactionId; }
    public String getPnr() { return pnr; }
    public BigDecimal getAmount() { return amount; }
    public String getMethod() { return method; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status=status; }
    @Override public String toString() { return transactionId + " | " + pnr + " | " + amount + " | " + method + " | " + status; }
}
