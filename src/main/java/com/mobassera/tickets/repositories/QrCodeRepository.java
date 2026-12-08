package com.mobassera.tickets.repositories;

import com.mobassera.tickets.domain.entities.QrCode;
import com.mobassera.tickets.enums.QrCodeStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, UUID> {
    
    Optional<QrCode> findByTicketIdAndTicketPurchaserId(UUID ticketId, UUID ticketPurchaserId);
    Optional<QrCode> findByIdAndStatus(UUID id, QrCodeStatus status);
}
