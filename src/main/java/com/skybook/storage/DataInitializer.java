package com.skybook.storage;
import com.skybook.enums.SeatClass;
import com.skybook.model.*;
import com.skybook.repository.FlightRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
public class DataInitializer {
    public void seedFlights(FlightRepository repo) {
        LocalDate date = LocalDate.now().plusDays(7);
        repo.save(flight("AI201", "Air India", "PNQ", "Pune", "DEL", "Delhi", date, "5500"));
        repo.save(flight("6E302", "IndiGo", "BOM", "Mumbai", "BLR", "Bengaluru", date, "4800"));
        repo.save(flight("UK405", "Vistara", "DEL", "Delhi", "BOM", "Mumbai", date, "6200"));
    }
    private Flight flight(String no, String airline, String fromCode, String from, String toCode, String to, LocalDate date, String fare) {
        List<Seat> seats = new ArrayList<>();
        for (int i=1; i<=20; i++) seats.add(new Seat(i + "A", SeatClass.ECONOMY));
        for (int i=1; i<=4; i++) seats.add(new Seat(i + "B", SeatClass.BUSINESS));
        return new Flight(no, airline, new Airport(fromCode, from + " Airport", from),
                new Airport(toCode, to + " Airport", to),
                LocalDateTime.of(date, java.time.LocalTime.of(9, 0)),
                LocalDateTime.of(date, java.time.LocalTime.of(11, 0)),
                new BigDecimal(fare), seats);
    }
}
