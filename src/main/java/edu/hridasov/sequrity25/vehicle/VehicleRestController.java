package edu.hridasov.sequrity25.vehicle;

/**
 * @author Dmytro
 * @version 1.0.0
 * @project sequrity25
 * @class VehicleRestController
 * @since 09.11.2025 - 22:39
 */

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicles")
@AllArgsConstructor
public class VehicleRestController {

    private final VehicleService service;

    // --- CRUD ---

    @GetMapping
    public List<Vehicle> getVehicles() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Vehicle getOneVehicle(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }

    @PostMapping
    public Vehicle create(@RequestBody Vehicle vehicle) {
        return service.create(vehicle);
    }

    @PutMapping
    public Vehicle update(@RequestBody Vehicle vehicle) {
        return service.update(vehicle);
    }

    // --- HELLO ENDPOINTS ---

    @GetMapping("/hello/user")
    public String helloUser() {
        return "Hello Vehicle User!";
    }

    @GetMapping("/hello/admin")
    public String helloAdmin() {
        return "Hello Vehicle Admin!";
    }

    @GetMapping("/hello/unknown")
    public String helloUnknown() {
        return "Hello Unknown Vehicle Entity!";
    }
}