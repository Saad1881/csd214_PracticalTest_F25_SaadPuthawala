package com.test.repositories;

import com.test.entities.VehicleEntity;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryVehicleRepository implements Repository<VehicleEntity> {

    private final Map<Long, VehicleEntity> database = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Optional<VehicleEntity> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public List<VehicleEntity> findAll() {
        return new ArrayList<>(database.values());
    }

    @Override
    public VehicleEntity save(VehicleEntity vehicle) {
        if (vehicle.getId() == null) {
            vehicle.setId(idGenerator.getAndIncrement());
        }
        database.put(vehicle.getId(), vehicle);
        return vehicle;
    }

    @Override
    public void deleteById(Long id) {
        database.remove(id);
    }
}