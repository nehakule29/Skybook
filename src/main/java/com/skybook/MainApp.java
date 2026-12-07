package com.skybook;
import com.skybook.model.*;
import com.skybook.repository.*;
import com.skybook.service.*;
import com.skybook.storage.DataInitializer;
import com.skybook.ui.*;
import com.skybook.util.FareCalculator;
import com.skybook.notification.EmailNotification;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserRepository userRepo = new UserRepository();
        FlightRepository flightRepo = new FlightRepository();
        BookingRepository bookingRepo = new BookingRepository();
        PaymentRepository paymentRepo = new PaymentRepository();

        AuthService auth = new AuthService(userRepo);
        auth.seedAdmin();
        new DataInitializer().seedFlights(flightRepo);

        FlightService flightService = new FlightService(flightRepo);
        SeatInventory inventory = new SeatInventory();
        NotificationService notifications = new NotificationService(new EmailNotification());
        PaymentService paymentService = new PaymentService(paymentRepo);
        TicketService ticketService = new TicketService();
        BookingService bookingService = new BookingService(flightService, bookingRepo, inventory, paymentService,
                new FareCalculator(), notifications, ticketService);
        CancellationService cancellationService = new CancellationService(bookingRepo, flightService, inventory, notifications);

        System.out.println("========================================");
        System.out.println("       SKYBOOK FLIGHT RESERVATIONS");
        System.out.println("========================================");
        System.out.println("Demo admin: admin@skybook.local / admin123");
        while (true) {
            System.out.println("\n1. Register  2. Login  3. List flights  0. Exit");
            System.out.print("Choice: ");
            String choice=scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Name: "); String name=scanner.nextLine();
                        System.out.print("Email: "); String email=scanner.nextLine();
                        System.out.print("Password: "); String password=scanner.nextLine();
                        System.out.print("Phone: "); String phone=scanner.nextLine();
                        Passenger p=auth.register(name,email,password,phone);
                        System.out.println("Registered: " + p);
                    }
                    case "2" -> {
                        System.out.print("Email: "); String email=scanner.nextLine();
                        System.out.print("Password: "); String password=scanner.nextLine();
                        User user=auth.login(email,password);
                        if (user instanceof Passenger p)
                            new PassengerMenu(scanner,p,flightService,bookingService,cancellationService).show();
                        else if (user instanceof Admin)
                            new AdminMenu(scanner,flightService).show();
                        else System.out.println("Staff portal is not enabled in this demo.");
                    }
                    case "3" -> flightService.all().forEach(System.out::println);
                    case "0" -> { System.out.println("Thank you for using SkyBook."); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (RuntimeException ex) { System.out.println("Error: " + ex.getMessage()); }
        }
    }
}
