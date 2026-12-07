package com.skybook.service;
import com.skybook.model.*;
import com.skybook.util.IdGenerator;
import java.time.LocalDateTime;
public class TicketService {
    public Ticket issue(Booking booking, Passenger passenger) {
        return new Ticket(IdGenerator.next("TKT"), booking.getPnr(), passenger.getName(),
                booking.getFlightNumber(), booking.getSeatNumber(), LocalDateTime.now());
    }
}
