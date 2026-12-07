package com.skybook.service;
import com.skybook.exception.*;
import com.skybook.model.*;
import com.skybook.repository.*;
import com.skybook.payment.PaymentStrategy;
import com.skybook.util.*;
import java.math.BigDecimal;
import java.util.List;

public class BookingService {
    private final FlightService flightService;
    private final BookingRepository bookings;
    private final SeatInventory inventory;
    private final PaymentService payments;
    private final FareCalculator fareCalculator;
    private final NotificationService notifications;
    private final TicketService tickets;

    public BookingService(FlightService flightService, BookingRepository bookings, SeatInventory inventory,
            PaymentService payments, FareCalculator fareCalculator, NotificationService notifications, TicketService tickets) {
        this.flightService=flightService; this.bookings=bookings; this.inventory=inventory;
        this.payments=payments; this.fareCalculator=fareCalculator; this.notifications=notifications; this.tickets=tickets;
    }
    public Booking book(Passenger passenger, String flightNo, String seatNo, PaymentStrategy strategy) {
        Flight flight = flightService.get(flightNo);
        inventory.reserve(flight, seatNo);
        String pnr = IdGenerator.next("PNR");
        BigDecimal amount = fareCalculator.calculate(flight.getBaseFare());
        try {
            payments.process(pnr, amount, strategy);
            Booking booking = new Booking(pnr, passenger.getId(), flightNo, seatNo, amount);
            bookings.save(booking);
            Ticket ticket = tickets.issue(booking, passenger);
            notifications.notify(passenger.getEmail(), "Booking confirmed. PNR: " + pnr + ", Ticket: " + ticket.ticketNumber());
            return booking;
        } catch (RuntimeException ex) {
            inventory.release(flight, seatNo);
            throw ex;
        }
    }
    public List<Booking> bookingsFor(Passenger passenger) { return bookings.findByPassenger(passenger.getId()); }
}
