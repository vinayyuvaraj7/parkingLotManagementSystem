package repositories;

import models.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotRepository {

    private Map<Long, ParkingLot> parkingLots = new HashMap<>();

    // Mock Gates
    Gate gate1 = new Gate(1L, 101, new Operator(1011L, "Alice"), GateType.ENTRY, GateStatus.OPEN);
    Gate gate2 = new Gate(2L, 102, new Operator(1021L, "Bob"), GateType.EXIT, GateStatus.OPEN);

    // Parking Spots
    ParkingSpot spot1 = new ParkingSpot(1001, ParkingSpotStatus.AVAILABLE, List.of(VehicleType.TWO_WHEELER, VehicleType.FOUR_WHEELER));
    ParkingSpot spot2 = new ParkingSpot(1002, ParkingSpotStatus.OCCUPIED, List.of(VehicleType.TWO_WHEELER, VehicleType.FOUR_WHEELER));

    // Parking Floors and Parking Spots can be similarly mocked or created as needed
    ParkingFloor floor1 = new ParkingFloor(201, List.of(spot1, spot2));

    MockDB mockDB = new MockDB();

    // Parking Lots
    ParkingLot parkingLot1 = new ParkingLot(
            List.of(floor1),
            List.of(mockDB.gateList().get(0), mockDB.gateList().get(1)),
            List.of(VehicleType.TWO_WHEELER, VehicleType.THREE_WHEELER, VehicleType.FOUR_WHEELER),
            SpotAssignmentStrategyType.RANDOM,
            FeeCalculationStrategyType.STANDARD,
            ParkingLotStatus.OPEN);

    public ParkingLotRepository() {
        parkingLots.put(1L, parkingLot1);
    }

    public ParkingLot findByGate(Gate gate){
        for(ParkingLot parkingLot : parkingLots.values()){
            for(Gate gateToCompare: parkingLot.getGates()){
                if(gate.getId().equals(gateToCompare.getId())){
                    return parkingLot;
                }
            }
        }
        return null;
    }
}
