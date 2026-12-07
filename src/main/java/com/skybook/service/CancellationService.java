package com.skybook.service;
import com.skybook.enums.BookingStatus;
import com.skybook.exception.BookingNotFoundException;
import com.skybook.model.*;
import com.skybook.repository.*;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
public class CancellationService {
    private final BookingRepository bookings;
    private final FlightService flights;
    private final SeatInventory inventory;
    private final NotificationService notifications;
    public CancellationService(BookingRepository bookings, FlightService flights, SeatInventory inventory, NotificationService notifications) {
        this.bookings=bookings; this.flights=flights; this.inventory=inventory; this.notifications=notifications;
    }
    public BigDecimal cancel(String pnr, Passenger passenger) {
        Booking b = bookings.findByPnr(pnr).orElseThrow(() -> new BookingNotFoundException("Invalid PNR"));
        if (!b.getPassengerId().equals(passenger.getId())) throw new SecurityException("This booking belongs to another passenger");
        if (b.getStatus() != BookingStatus.CONFIRMED) throw new IllegalStateException("Booking is not active");
        Flight f = flights.get(b.getFlightNumber());
        long hours = Duration.between(LocalDateTime.now(), f.getDeparture()).toHours();
        BigDecimal rate = hours > 48 ? new BigDecimal("0.10") : hours > 24 ? new BigDecimal("0.25") : hours > 6 ? new BigDecimal("0.50") : new BigDecimal("0.80");
        BigDecimal refund = b.getAmount().multiply(BigDecimal.ONE.subtract(rate));
        b.cancel(); inventory.release(f, b.getSeatNumber());
        notifications.notify(passenger.getEmail(), "Booking " + pnr + " cancelled. Estimated refund: Rs. " + refund);
        return refund;
    }
}
