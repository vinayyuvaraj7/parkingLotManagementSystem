package services;

import exceptions.GateNotFoundException;
import models.*;
import repositories.GateRepository;
import repositories.ParkingLotRepository;
import repositories.TicketRepository;
import repositories.VehicleRepository;
import strategies.SpotAssignmentStrategy;
import strategies.SpotAssignmentStrategyFactory;

import java.util.Date;
import java.util.Optional;

public class TicketService {

    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private ParkingLotRepository parkingLotRepository;
    private TicketRepository ticketRepository;

    public TicketService(GateRepository gateRepository,
                         VehicleRepository vehicleRepository,
                         ParkingLotRepository parkingLotRepository,
                         TicketRepository ticketRepository) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.ticketRepository = ticketRepository;
    }

    public Ticket issueTicket(String vehicleNumber,
                              VehicleType vehicleType,
                              String vehicleOwnerName,
                              Long gateId) throws GateNotFoundException {
        /*
        **  1. Validate vehicle details and gateId
        **  2. Check for available parking slots based on vehicleType
        **  3. Generate a unique ticket ID
        **  4. Create a Ticket object with entry time, vehicle details, gateId, and assigned slot
        **  5. Return the Ticket object
         */

        Ticket ticket = new Ticket();
        ticket.setEntryTime(new Date());

        // Get Gate Details
        Optional<Gate> gateOptional = gateRepository.findById(gateId);

        if(gateOptional.isEmpty()){
            throw new GateNotFoundException();
        }

        Gate gate = gateOptional.get();

        ticket.setGeneratedAt(gate);
        ticket.setGeneratedBy(gate.getOperator());

        // Get Vehicle Details
        Optional<Vehicle> vehicleOptional = vehicleRepository.findByNumber(vehicleNumber);

        Vehicle vehicle;

        if(vehicleOptional.isEmpty()){
            Vehicle newVehicle = new Vehicle(vehicleNumber, vehicleType, vehicleOwnerName);
            vehicle = vehicleRepository.save(newVehicle);
        } else {
            vehicle = vehicleOptional.get();
        }

        ticket.setVehicle(vehicle);

        // Assign Parking Spot based on Spot Assignment Strategy

        ParkingLot parkingLot = parkingLotRepository.findByGate(gate);
        SpotAssignmentStrategyType strategyType = parkingLot.getSpotAssignmentStrategyType();
        SpotAssignmentStrategy spotAssignmentStrategy = SpotAssignmentStrategyFactory.getStrategy(strategyType);
        ParkingSpot assignedSpot = spotAssignmentStrategy.assignSpot(vehicleType, parkingLot);

        ticket.setAssignedSpot(assignedSpot);

        ticket.setNumber(vehicleNumber + "_" + assignedSpot.getSpotNumber());

        // Save ticket to database or in-memory store
        return ticketRepository.save(ticket);
    }
}
