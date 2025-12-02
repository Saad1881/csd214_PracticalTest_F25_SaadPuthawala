package com.test.services;

import com.test.entities.*;
import com.test.repositories.Repository;
import java.util.List;

public class VehicleService {

    private final Repository<VehicleEntity> repository;

    public VehicleService(Repository<VehicleEntity> repository) {
        this.repository = repository;
    }

    // Create a new car
    public CarEntity createCar(String make, String model, int year, int numDoors) {
        CarEntity car = new CarEntity(make, model, year, numDoors);
        return (CarEntity) repository.save(car);
    }

    // Create a new motorcycle
    public MotorcycleEntity createMotorcycle(String make, String model, int year, boolean hasSidecar) {
        MotorcycleEntity motorcycle = new MotorcycleEntity(make, model, year, hasSidecar);
        return (MotorcycleEntity) repository.save(motorcycle);
    }

    // Get all vehicles
    public List<VehicleEntity> getAllVehicles() {
        return repository.findAll();
    }

    // Get vehicle by ID
    public VehicleEntity getVehicleById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with ID: " + id));
    }

    // Update vehicle
    public VehicleEntity updateVehicle(Long id, String make, String model, int year) {
        VehicleEntity vehicle = getVehicleById(id);
        vehicle.setMake(make);
        vehicle.setModel(model);
        vehicle.setYear(year);
        return repository.save(vehicle);
    }

    // Delete vehicle
    public void deleteVehicleById(Long id) {
        repository.deleteById(id);
    }

    // Update car specifically
    public CarEntity updateCar(Long id, String make, String model, int year, int numDoors) {
        VehicleEntity vehicle = getVehicleById(id);
        if (!(vehicle instanceof CarEntity)) {
            throw new RuntimeException("Vehicle with ID " + id + " is not a car");
        }
        CarEntity car = (CarEntity) vehicle;
        car.setMake(make);
        car.setModel(model);
        car.setYear(year);
        car.setNumDoors(numDoors);
        return (CarEntity) repository.save(car);
    }

    // Update motorcycle specifically
    public MotorcycleEntity updateMotorcycle(Long id, String make, String model, int year, boolean hasSidecar) {
        VehicleEntity vehicle = getVehicleById(id);
        if (!(vehicle instanceof MotorcycleEntity)) {
            throw new RuntimeException("Vehicle with ID " + id + " is not a motorcycle");
        }
        MotorcycleEntity motorcycle = (MotorcycleEntity) vehicle;
        motorcycle.setMake(make);
        motorcycle.setModel(model);
        motorcycle.setYear(year);
        motorcycle.setHasSidecar(hasSidecar);
        return (MotorcycleEntity) repository.save(motorcycle);
    }
}