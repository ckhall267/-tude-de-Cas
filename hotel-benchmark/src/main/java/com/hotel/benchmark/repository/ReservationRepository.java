package com.hotel.benchmark.repository;

import com.hotel.benchmark.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
