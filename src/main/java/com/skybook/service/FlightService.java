package com.skybook.service;
import com.skybook.exception.FlightNotFoundException;
import com.skybook.model.Flight;
import com.skybook.repository.FlightRepository;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
public class FlightService {
    private final FlightRepository flights;
    public FlightService(FlightRepository flights) { this.flights = flights; }
    public List<Flight> search(String from, String to, LocalDate date) {
        return flights.findAll().stream()
            .filter(f -> f.getOrigin().city().equalsIgnoreCase(from))
            .filter(f -> f.getDestination().city().equalsIgnoreCase(to))
            .filter(f -> f.getDeparture().toLocalDate().equals(date))
            .filter(f -> f.getStatus() == com.skybook.enums.FlightStatus.SCHEDULED)
            .sorted(Comparator.comparing(Flight::getDeparture)).toList();
    }
    public Flight get(String number) {
        return flights.findByNumber(number).orElseThrow(() -> new FlightNotFoundException("No flight: " + number));
    }
    public List<Flight> all() { return flights.findAll(); }
}
