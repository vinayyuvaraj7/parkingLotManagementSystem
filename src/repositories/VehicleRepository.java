package repositories;

import models.Vehicle;
import models.VehicleType;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class VehicleRepository {
    private Map<Long, Vehicle> vehicles = new HashMap<>();
    private Long vehicleIdCounter = 0L;

    public VehicleRepository() {
        vehicles.put(1L, new Vehicle("KA01AB1234", VehicleType.FOUR_WHEELER, "John Doe"));
        vehicles.put(2L, new Vehicle("KA02CD5678", VehicleType.TWO_WHEELER, "Jane Smith"));
    }

    public Optional<Vehicle> findByNumber(String number) {
        for(Vehicle vehicle : vehicles.values()){
            if(vehicle.getNumber().equals(number)){
                return Optional.of(vehicle);
            }
        }
        return Optional.empty();
    }

    public Vehicle save(Vehicle vehicle) {
        vehicleIdCounter++;
        vehicle.setId(vehicleIdCounter);
        vehicles.put(vehicleIdCounter, vehicle);

        return vehicle;
    }
}
