package strategies;

import models.*;

import java.util.List;

public class RandomSpotAssignmentStrategy implements SpotAssignmentStrategy {

    @Override
    public ParkingSpot assignSpot(VehicleType vehicleType, ParkingLot parkingLot) {
        List<ParkingFloor> parkingFloors = parkingLot.getParkingFloors();
        for(ParkingFloor pf : parkingFloors) {
            for(ParkingSpot ps: pf.getParkingSpots()) {
                if(ps.getParkingSpotStatus().equals(ParkingSpotStatus.AVAILABLE)
                        && ps.getSupportedVehicleTypes().contains(vehicleType)) {
                    return ps;
                }
            }
        }

        return null;
    }
}
