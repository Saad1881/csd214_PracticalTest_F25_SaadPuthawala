package com.test.repositories;

import com.test.entities.VehicleEntity;
import jakarta.persistence.*;

import java.util.List;
import java.util.Optional;

public class MySQLVehicleRepository implements Repository<VehicleEntity> {

    private final EntityManagerFactory emf;

    public MySQLVehicleRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public Optional<VehicleEntity> findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            VehicleEntity vehicle = em.find(VehicleEntity.class, id);
            return Optional.ofNullable(vehicle);
        } finally {
            em.close();
        }
    }

    @Override
    public List<VehicleEntity> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<VehicleEntity> query = em.createQuery(
                    "SELECT v FROM VehicleEntity v", VehicleEntity.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public VehicleEntity save(VehicleEntity vehicle) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            if (vehicle.getId() == null) {
                em.persist(vehicle);
            } else {
                vehicle = em.merge(vehicle);
            }
            transaction.commit();
            return vehicle;
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to save vehicle", e);
        } finally {
            em.close();
        }
    }

    @Override
    public void deleteById(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            VehicleEntity vehicle = em.find(VehicleEntity.class, id);
            if (vehicle != null) {
                em.remove(vehicle);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to delete vehicle", e);
        } finally {
            em.close();
        }
    }

    public void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}