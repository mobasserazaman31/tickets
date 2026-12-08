package com.mobassera.tickets.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mobassera.tickets.domain.entities.TicketValidation;
import java.util.UUID;
public interface TicketValidationRepository extends JpaRepository<TicketValidation, UUID> {
    
}
