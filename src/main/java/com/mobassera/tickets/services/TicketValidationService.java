package com.mobassera.tickets.services;
import com.mobassera.tickets.domain.entities.TicketValidation;
import java.util.UUID;
public interface TicketValidationService {
    TicketValidation validateTicketByQrCode(UUID qrCodeId);
    TicketValidation validateTicketManually(UUID ticketId);
}
