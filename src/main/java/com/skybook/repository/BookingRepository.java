package com.skybook.repository;
import com.skybook.model.Booking;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public class BookingRepository {
    private final Map<String, Booking> bookings = new ConcurrentHashMap<>();
    public void save(Booking booking) { bookings.put(booking.getPnr(), booking); }
    public Optional<Booking> findByPnr(String pnr) { return Optional.ofNullable(bookings.get(pnr)); }
    public List<Booking> findByPassenger(String passengerId) {
        return bookings.values().stream().filter(b -> b.getPassengerId().equals(passengerId)).toList();
    }
    public Collection<Booking> findAll() { return List.copyOf(bookings.values()); }
}
