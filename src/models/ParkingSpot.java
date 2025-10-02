package models;

import java.util.List;

public class ParkingSpot extends BaseModel {
    private int spotNumber;
    private ParkingSpotStatus parkingSpotStatus;
    private List<VehicleType> supportedVehicleTypes;

    public ParkingSpot(int spotNumber, ParkingSpotStatus parkingSpotStatus, List<VehicleType> supportedVehicleTypes) {
        this.spotNumber = spotNumber;
        this.parkingSpotStatus = parkingSpotStatus;
        this.supportedVehicleTypes = supportedVehicleTypes;
    }

    public int getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(int spotNumber) {
        this.spotNumber = spotNumber;
    }

    public ParkingSpotStatus getParkingSpotStatus() {
        return parkingSpotStatus;
    }

    public void setParkingSpotStatus(ParkingSpotStatus parkingSpotStatus) {
        this.parkingSpotStatus = parkingSpotStatus;
    }

    public List<VehicleType> getSupportedVehicleTypes() {
        return supportedVehicleTypes;
    }

    public void setSupportedVehicleTypes(List<VehicleType> supportedVehicleTypes) {
        this.supportedVehicleTypes = supportedVehicleTypes;
    }
}
