package com.skybook.ui;
import com.skybook.service.FlightService;
import java.util.Scanner;
public class AdminMenu extends ConsoleMenu {
    private final FlightService flights;
    public AdminMenu(Scanner scanner, FlightService flights) { super(scanner); this.flights=flights; }
    public void show() {
        System.out.println("\nADMIN DASHBOARD");
        flights.all().forEach(System.out::println);
        System.out.println("Admin flight creation/editing is a planned extension.");
    }
}
