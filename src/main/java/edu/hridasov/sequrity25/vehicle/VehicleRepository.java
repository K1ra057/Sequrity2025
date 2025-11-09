package edu.hridasov.sequrity25.vehicle;

/**
 * @author Dmytro
 * @version 1.0.0
 * @project sequrity25
 * @class VehicleRepository
 * @since 09.11.2025 - 22:39
 */


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends MongoRepository<Vehicle, String> {
}
