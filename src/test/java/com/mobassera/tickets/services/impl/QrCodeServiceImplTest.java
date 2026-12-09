package com.mobassera.tickets.services.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.mock;

import java.util.Base64;

import org.junit.jupiter.api.Test;

import com.google.zxing.qrcode.QRCodeWriter;
import com.mobassera.tickets.domain.entities.QrCode;
import com.mobassera.tickets.domain.entities.Ticket;
import com.mobassera.tickets.repositories.QrCodeRepository;

class QrCodeServiceImplTest {

    @Test
    void generatesAndSavesQrCodeForTicket() {
        QrCodeRepository repository = mock(QrCodeRepository.class);
        when(repository.saveAndFlush(any(QrCode.class))).thenAnswer(invocation -> invocation.getArgument(0));
        QrCodeServiceImpl service = new QrCodeServiceImpl(new QRCodeWriter(), repository);
        Ticket ticket = new Ticket();

        QrCode qrCode = service.generateQrCode(ticket);

        assertNotNull(qrCode.getId());
        assertSame(ticket, qrCode.getTicket());
        assertTrue(Base64.getDecoder().decode(qrCode.getValue()).length > 0);
        verify(repository).saveAndFlush(qrCode);
    }
}
