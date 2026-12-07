package com.skybook.ui;
import java.util.Scanner;
public abstract class ConsoleMenu {
    protected final Scanner scanner;
    protected ConsoleMenu(Scanner scanner) { this.scanner = scanner; }
    protected String ask(String prompt) { System.out.print(prompt); return scanner.nextLine().trim(); }
    protected void line() { System.out.println("-----------------------------------------------"); }
}
