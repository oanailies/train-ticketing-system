package com.train.ticket_service.domain.repository;

import com.train.ticket_service.domain.model.Station;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StationRepository extends JpaRepository<Station, Long> {

    Optional<Station> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);
}