package com.test;

import com.test.repositories.*;
import com.test.services.VehicleService;
import com.test.presentation.App;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Vehicle Inventory Management System ===");
        System.out.println("Select data source:");
        System.out.println("1. In-Memory Repository");
        System.out.println("2. MySQL Database Repository");
        System.out.print("Enter your choice (1 or 2): ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Repository<com.test.entities.VehicleEntity> repository = null;
        EntityManagerFactory emf = null;

        try {
            if (choice == 1) {
                System.out.println("Using In-Memory Repository...");
                repository = new InMemoryVehicleRepository();
            } else if (choice == 2) {
                System.out.println("Using MySQL Database Repository...");
                emf = Persistence.createEntityManagerFactory("vehicle-persistence-unit");
                repository = new MySQLVehicleRepository(emf);
            } else {
                System.out.println("Invalid choice. Using In-Memory Repository by default.");
                repository = new InMemoryVehicleRepository();
            }

            // Create service with injected repository
            VehicleService vehicleService = new VehicleService(repository);

            // Create app with injected service
            App app = new App(vehicleService);

            // Run the application
            app.run();

        } catch (Exception e) {
            System.err.println("Application error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Clean up resources
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
            scanner.close();
        }
    }
}