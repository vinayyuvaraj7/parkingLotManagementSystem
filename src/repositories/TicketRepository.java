package repositories;

import models.Ticket;

import java.util.HashMap;
import java.util.Map;

public class TicketRepository {
    private Map<Long, Ticket> tickets = new HashMap<>();
    private Long ticketIdCounter = 0L;

    public Ticket save(Ticket ticket) {
        // Logic to save the ticket to the database
        ticketIdCounter++;
        ticket.setId(ticketIdCounter);
        tickets.put(ticketIdCounter, ticket);

        return ticket;
    }
}
