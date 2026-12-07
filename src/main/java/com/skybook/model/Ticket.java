package com.skybook.model;
import java.io.Serializable;
import java.time.LocalDateTime;
public record Ticket(String ticketNumber, String pnr, String passengerName, String flightNumber,
                     String seatNumber, LocalDateTime issuedAt) implements Serializable {}
