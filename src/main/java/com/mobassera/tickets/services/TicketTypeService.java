package com.mobassera.tickets.services;
import java.util.UUID;
import com.mobassera.tickets.domain.entities.Ticket;

public interface TicketTypeService {
    Ticket purchaseTicket(UUID purchaserId, UUID ticketTypeId);
    
}
