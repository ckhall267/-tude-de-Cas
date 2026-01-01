package com.hotel.benchmark.repository;

import com.hotel.benchmark.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
