package com.mobassera.tickets.services;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.mobassera.tickets.domain.entities.Ticket;
import java.util.Optional;
public interface TicketService {
    Page<Ticket> listTicketsForUser(UUID purchaserId, Pageable pageable);
    Optional<Ticket> getTicketForUser(UUID ticketId, UUID purchaserId);
}
