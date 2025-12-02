package com.test.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "motorcycles")
public class MotorcycleEntity extends VehicleEntity {

    @Column(name = "has_sidecar")
    private boolean hasSidecar;

    // Constructors
    public MotorcycleEntity() {}

    public MotorcycleEntity(String make, String model, int year, boolean hasSidecar) {
        super(make, model, year);
        this.hasSidecar = hasSidecar;
    }

    // Getter and Setter
    public boolean isHasSidecar() { return hasSidecar; }
    public void setHasSidecar(boolean hasSidecar) { this.hasSidecar = hasSidecar; }

    @Override
    public String toString() {
        String sidecarInfo = hasSidecar ? "with sidecar" : "without sidecar";
        return String.format("MOTORCYCLE - %s | %s", super.toString(), sidecarInfo);
    }
}