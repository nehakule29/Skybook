package com.skybook.service;
import com.skybook.exception.SeatUnavailableException;
import com.skybook.model.*;
public class SeatInventory {
    public synchronized void reserve(Flight flight, String seatNumber) {
        Seat seat = flight.getSeat(seatNumber);
        if (seat == null || !seat.reserve()) throw new SeatUnavailableException("Seat " + seatNumber + " is unavailable");
    }
    public synchronized void release(Flight flight, String seatNumber) {
        Seat seat = flight.getSeat(seatNumber);
        if (seat != null) seat.release();
    }
}
