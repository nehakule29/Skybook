package com.skybook.model;
import com.skybook.enums.FlightStatus;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Flight implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String number;
    private final String airline;
    private final Airport origin;
    private final Airport destination;
    private final LocalDateTime departure;
    private final LocalDateTime arrival;
    private final BigDecimal baseFare;
    private final Map<String, Seat> seats = new ConcurrentHashMap<>();
    private FlightStatus status = FlightStatus.SCHEDULED;

    public Flight(String number, String airline, Airport origin, Airport destination,
                  LocalDateTime departure, LocalDateTime arrival, BigDecimal baseFare, List<Seat> seats) {
        if (!departure.isBefore(arrival)) throw new IllegalArgumentException("Departure must be before arrival");
        this.number = number; this.airline = airline; this.origin = origin; this.destination = destination;
        this.departure = departure; this.arrival = arrival; this.baseFare = baseFare;
        for (Seat seat : seats) this.seats.put(seat.getNumber(), seat);
    }
    public String getNumber() { return number; }
    public String getAirline() { return airline; }
    public Airport getOrigin() { return origin; }
    public Airport getDestination() { return destination; }
    public LocalDateTime getDeparture() { return departure; }
    public LocalDateTime getArrival() { return arrival; }
    public BigDecimal getBaseFare() { return baseFare; }
    public FlightStatus getStatus() { return status; }
    public void setStatus(FlightStatus status) { this.status = status; }
    public Collection<Seat> getSeats() { return Collections.unmodifiableCollection(seats.values()); }
    public Seat getSeat(String seatNo) { return seats.get(seatNo); }
    public long getAvailableSeats() { return seats.values().stream().filter(s -> s.getStatus() == com.skybook.enums.SeatStatus.AVAILABLE).count(); }
    @Override public String toString() {
        return number + " | " + airline + " | " + origin.city() + " -> " + destination.city()
            + " | " + departure + " | " + baseFare + " | seats: " + getAvailableSeats();
    }
}
