package com.mobassera.tickets.services;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.mobassera.tickets.domain.entities.Ticket;
public interface TicketService {
    Page<Ticket> listTicketsForUser(UUID purchaserId, Pageable pageable);
}
