package com.skybook.model;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record Cancellation(String pnr, BigDecimal fee, BigDecimal refund, LocalDateTime cancelledAt)
        implements Serializable {}
