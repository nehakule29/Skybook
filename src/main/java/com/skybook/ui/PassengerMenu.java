package com.skybook.ui;
import com.skybook.model.*;
import com.skybook.payment.*;
import com.skybook.service.*;
import java.time.LocalDate;
import java.util.Scanner;

public class PassengerMenu extends ConsoleMenu {
    private final Passenger passenger;
    private final FlightService flights;
    private final BookingService bookings;
    private final CancellationService cancellations;
    public PassengerMenu(Scanner scanner, Passenger passenger, FlightService flights, BookingService bookings, CancellationService cancellations) {
        super(scanner); this.passenger=passenger; this.flights=flights; this.bookings=bookings; this.cancellations=cancellations;
    }
    public void show() {
        while (true) {
            System.out.println("\nWelcome, " + passenger.getName());
            System.out.println("1. Search flights  2. My bookings  3. Cancel booking  0. Logout");
            String choice=ask("Choice: ");
            try {
                switch (choice) {
                    case "1" -> searchAndBook();
                    case "2" -> bookings.bookingsFor(passenger).forEach(System.out::println);
                    case "3" -> System.out.println("Estimated refund: Rs. " + cancellations.cancel(ask("PNR: "), passenger));
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (RuntimeException ex) { System.out.println("Operation failed: " + ex.getMessage()); }
        }
    }
    private void searchAndBook() {
        String from=ask("From city: "), to=ask("To city: ");
        LocalDate date=LocalDate.parse(ask("Date (yyyy-mm-dd): "));
        var results=flights.search(from,to,date);
        if (results.isEmpty()) { System.out.println("No flights found."); return; }
        results.forEach(System.out::println);
        String flightNo=ask("Flight number: ");
        String seat=ask("Seat (e.g. 1A): ");
        String method=ask("Payment method (1 UPI, 2 CARD, 3 CASH): ");
        PaymentStrategy strategy=switch(method) {
            case "1" -> new UpiPayment();
            case "2" -> new CardPayment();
            case "3" -> new CashPayment();
            default -> throw new IllegalArgumentException("Unknown payment method");
        };
        System.out.println("Confirmed: " + bookings.book(passenger,flightNo,seat,strategy));
    }
}
