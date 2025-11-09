package edu.hridasov.sequrity25.vehicle;

/**
 * @author Dmytro
 * @version 1.0.0
 * @project sequrity25
 * @class VehicleService
 * @since 09.11.2025 - 22:39
 */

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class VehicleService {

    private final VehicleRepository repository;

    private List<Vehicle> vehicles;

    @PostConstruct
    void init() {
        vehicles = new ArrayList<>();

        vehicles.add(new Vehicle("1", "Car", "Passenger vehicle"));
        vehicles.add(new Vehicle("2", "Truck", "Cargo transport"));
        vehicles.add(new Vehicle("3", "Motorcycle", "Two-wheeled vehicle"));

        // Видаляємо старі записи перед ініціалізацією
        repository.deleteAll();
        repository.saveAll(vehicles);
    }

    public List<Vehicle> getAll() {
        return repository.findAll();
    }

    public Vehicle getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Vehicle create(Vehicle vehicle) {
        return repository.save(vehicle);
    }

    public Vehicle update(Vehicle vehicle) {
        return repository.save(vehicle);
    }
}
