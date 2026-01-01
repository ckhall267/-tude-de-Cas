package com.hotel.benchmark.repository;

import com.hotel.benchmark.model.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChambreRepository extends JpaRepository<Chambre, Long> {
}
