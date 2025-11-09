package edu.hridasov.sequrity25.vehicle;

/**
 * @author Dmytro
 * @version 1.0.0
 * @project sequrity25
 * @class Vehicle
 * @since 09.11.2025 - 22:39
 */

import lombok.*;
import org.springframework.data.annotation.Id;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Vehicle {

    @Id
    private String id;
    private String name;
    private String description;

    public Vehicle(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Vehicle vehicle)) return false;

        return getId().equals(vehicle.getId());
    }

    @Override
    public int hashCode() {
        return getId().hashCode();
    }

}
