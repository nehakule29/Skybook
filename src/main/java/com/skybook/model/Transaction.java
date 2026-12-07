package com.skybook.model;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record Transaction(String id, String reference, BigDecimal amount, LocalDateTime createdAt) implements Serializable {}
