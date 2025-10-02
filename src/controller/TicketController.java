package controller;

import dtos.IssueTicketRequestDTO;
import dtos.IssueTicketResponseDTO;
import dtos.ResponseStatus;
import exceptions.GateNotFoundException;
import models.Ticket;
import services.TicketService;

public class TicketController {

    private TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public IssueTicketResponseDTO IssueTicket(IssueTicketRequestDTO issueTicketRequestDTO) {
        IssueTicketResponseDTO responseDTO = new IssueTicketResponseDTO();
        Ticket ticket = null;
        try {
            ticket = ticketService.issueTicket(issueTicketRequestDTO.getVehicleNumber(),
                    issueTicketRequestDTO.getVehicleType(),
                    issueTicketRequestDTO.getVehicleOwnerName(),
                    issueTicketRequestDTO.getGateId());
        } catch (GateNotFoundException e) {
            responseDTO.setResponseStatus(ResponseStatus.FAILURE);
            responseDTO.setFailureReason("Gate not found");
        }

        responseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        responseDTO.setTicket(ticket);

        return responseDTO;
    }
}
