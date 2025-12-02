package com.test.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "cars")
public class CarEntity extends VehicleEntity {

    @Column(name = "num_doors")
    private int numDoors;

    // Constructors
    public CarEntity() {}

    public CarEntity(String make, String model, int year, int numDoors) {
        super(make, model, year);
        this.numDoors = numDoors;
    }

    // Getter and Setter
    public int getNumDoors() { return numDoors; }
    public void setNumDoors(int numDoors) { this.numDoors = numDoors; }

    @Override
    public String toString() {
        return String.format("CAR - %s | Doors: %d", super.toString(), numDoors);
    }
}