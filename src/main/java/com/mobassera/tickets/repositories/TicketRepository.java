package com.mobassera.tickets.repositories;
import java.util.UUID;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mobassera.tickets.domain.entities.Ticket;


/**
 * TicketRepository
 */
public interface TicketRepository extends JpaRepository<Ticket, UUID> {
    int countByTicketTypeId(UUID ticketTypeId);
    Page<Ticket> findByPurchaserId(UUID purchaserId, Pageable pageable);
    Optional<Ticket> findByIdAndPurchaserId(UUID id, UUID purchaserId);

}
