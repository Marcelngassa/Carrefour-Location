package com.example.carrefourlocation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.carrefourlocation.model.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
