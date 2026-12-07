package com.skybook.model;
import com.skybook.enums.BookingStatus;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public class Booking implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String pnr;
    private final String passengerId;
    private final String flightNumber;
    private final String seatNumber;
    private final BigDecimal amount;
    private final LocalDateTime createdAt;
    private BookingStatus status;
    public Booking(String pnr, String passengerId, String flightNumber, String seatNumber, BigDecimal amount) {
        this.pnr=pnr; this.passengerId=passengerId; this.flightNumber=flightNumber;
        this.seatNumber=seatNumber; this.amount=amount; this.createdAt=LocalDateTime.now();
        this.status=BookingStatus.CONFIRMED;
    }
    public String getPnr() { return pnr; }
    public String getPassengerId() { return passengerId; }
    public String getFlightNumber() { return flightNumber; }
    public String getSeatNumber() { return seatNumber; }
    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public BookingStatus getStatus() { return status; }
    public void cancel() { status = BookingStatus.CANCELLED; }
    @Override public String toString() { return pnr + " | " + flightNumber + " | Seat " + seatNumber + " | " + amount + " | " + status; }
}
