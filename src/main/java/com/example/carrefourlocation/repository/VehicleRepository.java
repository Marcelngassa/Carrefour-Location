package com.example.carrefourlocation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.carrefourlocation.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
