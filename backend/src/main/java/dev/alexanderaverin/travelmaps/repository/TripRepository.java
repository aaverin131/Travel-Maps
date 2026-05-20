package dev.alexanderaverin.travelmaps.repository;

import dev.alexanderaverin.travelmaps.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TripRepository extends JpaRepository<Trip, UUID> {
    // Spring Data JPA provides the standard CRUD surface. Custom finder
    // methods (e.g. findByUserId) may be added here as the API grows.
}
