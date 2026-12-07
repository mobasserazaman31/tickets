package com.mobassera.tickets.services;
import com.mobassera.tickets.domain.entities.QrCode;
import com.mobassera.tickets.domain.entities.Ticket;

public interface QrCodeService {

    QrCode generateQrCode(Ticket ticket);
    
}
