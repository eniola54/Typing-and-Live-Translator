package com.beer.smartTyping.main;

import com.beer.smartTyping.model.User;
import com.beer.smartTyping.service.AuthService;

import java.util.Scanner;

public class Testing {
    private static AuthService authService = new AuthService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SmartTyping ===");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleSignUp();
                case "2" -> handleLogin();
                case "3" -> { running = false; System.out.println("Goodbye!"); }
                default  -> System.out.println("Invalid option, try again.");
            }
        }

        scanner.close();
    }

    // ─── SIGN UP FLOW ───────────────────────────────────────────────────────────

    private static void handleSignUp() {
        System.out.println("\n--- Sign Up ---");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = authService.signUp(name, email, password);
        if (user != null) {
            System.out.println("Your ID is: " + user.getId());
        }
    }

    // ─── LOGIN FLOW ─────────────────────────────────────────────────────────────

    private static void handleLogin() {
        System.out.println("\n--- Login ---");

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = authService.login(email, password);
        if (user != null) {
            System.out.println("Logged in as: " + user);
        }
    }


}