package com.skybook.repository;
import com.skybook.model.Flight;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public class FlightRepository {
    private final Map<String, Flight> flights = new ConcurrentHashMap<>();
    public void save(Flight flight) { flights.put(flight.getNumber(), flight); }
    public Optional<Flight> findByNumber(String number) { return Optional.ofNullable(flights.get(number)); }
    public List<Flight> findAll() { return new ArrayList<>(flights.values()); }
}
