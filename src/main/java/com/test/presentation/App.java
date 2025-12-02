package com.test.presentation;

import com.test.entities.*;
import com.test.services.VehicleService;
import java.util.List;
import java.util.Scanner;

public class App {

    private final VehicleService vehicleService;
    private final Scanner scanner;

    public App(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> addVehicle();
                case 2 -> listAllVehicles();
                case 3 -> updateVehicle();
                case 4 -> deleteVehicle();
                case 5 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private void displayMenu() {
        System.out.println("\n=== Vehicle Inventory Management System ===");
        System.out.println("1. Add Vehicle");
        System.out.println("2. List All Vehicles");
        System.out.println("3. Update Vehicle");
        System.out.println("4. Delete Vehicle");
        System.out.println("5. Quit");
        System.out.println("==========================================");
    }

    private void addVehicle() {
        System.out.println("\n--- Add New Vehicle ---");
        System.out.println("1. Car");
        System.out.println("2. Motorcycle");
        int typeChoice = getIntInput("Select vehicle type: ");

        String make = getStringInput("Enter make: ");
        String model = getStringInput("Enter model: ");
        int year = getIntInput("Enter year: ");

        if (typeChoice == 1) {
            int numDoors = getIntInput("Enter number of doors: ");
            CarEntity car = vehicleService.createCar(make, model, year, numDoors);
            System.out.println("Car added successfully! ID: " + car.getId());
        } else if (typeChoice == 2) {
            String sidecarInput = getStringInput("Has sidecar? (yes/no): ");
            boolean hasSidecar = sidecarInput.equalsIgnoreCase("yes");
            MotorcycleEntity motorcycle = vehicleService.createMotorcycle(make, model, year, hasSidecar);
            System.out.println("Motorcycle added successfully! ID: " + motorcycle.getId());
        } else {
            System.out.println("Invalid vehicle type.");
        }
    }

    private void listAllVehicles() {
        System.out.println("\n--- All Vehicles ---");
        List<VehicleEntity> vehicles = vehicleService.getAllVehicles();

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (VehicleEntity vehicle : vehicles) {
                System.out.println(vehicle);
            }
        }
        System.out.println("Total vehicles: " + vehicles.size());
    }

    private void updateVehicle() {
        System.out.println("\n--- Update Vehicle ---");
        Long id = getLongInput("Enter vehicle ID to update: ");

        try {
            VehicleEntity vehicle = vehicleService.getVehicleById(id);
            System.out.println("Current vehicle: " + vehicle);

            String make = getStringInput("Enter new make (or press Enter to keep current): ");
            String model = getStringInput("Enter new model (or press Enter to keep current): ");
            String yearInput = getStringInput("Enter new year (or press Enter to keep current): ");

            if (vehicle instanceof CarEntity) {
                CarEntity car = (CarEntity) vehicle;
                String doorsInput = getStringInput("Enter new number of doors (or press Enter to keep current): ");

                if (!make.isEmpty()) car.setMake(make);
                if (!model.isEmpty()) car.setModel(model);
                if (!yearInput.isEmpty()) car.setYear(Integer.parseInt(yearInput));
                if (!doorsInput.isEmpty()) car.setNumDoors(Integer.parseInt(doorsInput));

                vehicleService.updateCar(car.getId(), car.getMake(), car.getModel(),
                        car.getYear(), car.getNumDoors());
            } else if (vehicle instanceof MotorcycleEntity) {
                MotorcycleEntity motorcycle = (MotorcycleEntity) vehicle;
                String sidecarInput = getStringInput("Has sidecar? (yes/no or press Enter to keep current): ");

                if (!make.isEmpty()) motorcycle.setMake(make);
                if (!model.isEmpty()) motorcycle.setModel(model);
                if (!yearInput.isEmpty()) motorcycle.setYear(Integer.parseInt(yearInput));
                if (!sidecarInput.isEmpty()) {
                    motorcycle.setHasSidecar(sidecarInput.equalsIgnoreCase("yes"));
                }

                vehicleService.updateMotorcycle(motorcycle.getId(), motorcycle.getMake(),
                        motorcycle.getModel(), motorcycle.getYear(),
                        motorcycle.isHasSidecar());
            }

            System.out.println("Vehicle updated successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteVehicle() {
        System.out.println("\n--- Delete Vehicle ---");
        Long id = getLongInput("Enter vehicle ID to delete: ");

        try {
            vehicleService.deleteVehicleById(id);
            System.out.println("Vehicle deleted successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Helper methods for input
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private Long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}