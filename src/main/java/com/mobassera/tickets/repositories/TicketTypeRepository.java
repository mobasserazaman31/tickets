package com.mobassera.tickets.repositories;

import java.util.UUID;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mobassera.tickets.domain.entities.TicketType;

import jakarta.persistence.LockModeType;

/**
 * TicketTypeRepository
 */
public interface TicketTypeRepository extends JpaRepository<TicketType, UUID> {

    @Query("SELECT t FROM TicketType t WHERE t.id = :id")
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<TicketType> findByIdWithLock(@Param("id") UUID ticketTypeId);

}
