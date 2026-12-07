package com.mobassera.tickets.repositories;

import com.mobassera.tickets.domain.entities.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, UUID> {
    
    
}
