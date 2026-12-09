package com.mobassera.tickets.services.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.domain.entities.QrCode;
import com.mobassera.tickets.domain.entities.Ticket;
import com.mobassera.tickets.domain.entities.TicketType;
import com.mobassera.tickets.domain.entities.TicketValidation;
import com.mobassera.tickets.enums.TicketValidationStatus;
import com.mobassera.tickets.enums.TicketValidationMethod;
import com.mobassera.tickets.repositories.QrCodeRepository;
import com.mobassera.tickets.repositories.TicketRepository;
import com.mobassera.tickets.repositories.TicketValidationRepository;

class TicketValidationExpiryTest {
    @Test
    void qrAndManualValidationExpireAtTheEventEnd() {
        Instant end = Instant.parse("2027-06-16T02:00:00Z");
        UUID id = UUID.randomUUID();
        Event event = new Event();
        event.setEnd(end);
        TicketType ticketType = new TicketType();
        ticketType.setEvent(event);
        Ticket ticket = new Ticket();
        ticket.setTicketType(ticketType);
        QrCode qrCode = new QrCode();
        qrCode.setTicket(ticket);
        QrCodeRepository qrCodes = mock(QrCodeRepository.class);
        TicketRepository tickets = mock(TicketRepository.class);
        TicketValidationRepository validations = mock(TicketValidationRepository.class);
        when(qrCodes.findById(id)).thenReturn(Optional.of(qrCode));
        when(tickets.findById(id)).thenReturn(Optional.of(ticket));
        when(validations.save(any(TicketValidation.class))).thenAnswer(invocation -> invocation.getArgument(0));
        for (Instant now : new Instant[] {end.minusNanos(1), end, end.plusNanos(1)}) {
            TicketValidationServiceImpl service = new TicketValidationServiceImpl(
                    qrCodes, tickets, validations, Clock.fixed(now, ZoneOffset.UTC));
            TicketValidation result = service.validateTicketByQrCode(id);
            TicketValidationStatus expected = now.isBefore(end)
                    ? TicketValidationStatus.VALID : TicketValidationStatus.EXPIRED;
            assertEquals(expected, result.getStatus());
            assertEquals(TicketValidationMethod.QR_CODE, result.getValidationMethod());
            assertSame(ticket, result.getTicket());
            TicketValidation manualResult = service.validateTicketManually(id);
            assertEquals(expected, manualResult.getStatus());
            assertEquals(TicketValidationMethod.MANUAL, manualResult.getValidationMethod());
            assertSame(ticket, manualResult.getTicket());
        }
    }

    @Test
    void bothMethodsRejectPreviouslyValidatedTicketsBeforeEventEnds() {
        Instant end = Instant.parse("2027-06-16T02:00:00Z");
        UUID id = UUID.randomUUID();
        Event event = new Event();
        event.setEnd(end);
        TicketType ticketType = new TicketType();
        ticketType.setEvent(event);
        Ticket ticket = new Ticket();
        ticket.setTicketType(ticketType);
        TicketValidation previous = new TicketValidation();
        previous.setStatus(TicketValidationStatus.VALID);
        ticket.getValidations().add(previous);
        QrCode qrCode = new QrCode();
        qrCode.setTicket(ticket);
        QrCodeRepository qrCodes = mock(QrCodeRepository.class);
        TicketRepository tickets = mock(TicketRepository.class);
        TicketValidationRepository validations = mock(TicketValidationRepository.class);
        when(qrCodes.findById(id)).thenReturn(Optional.of(qrCode));
        when(tickets.findById(id)).thenReturn(Optional.of(ticket));
        when(validations.save(any(TicketValidation.class))).thenAnswer(invocation -> invocation.getArgument(0));
        TicketValidationServiceImpl service = new TicketValidationServiceImpl(
                qrCodes, tickets, validations, Clock.fixed(end.minusSeconds(1), ZoneOffset.UTC));
        assertEquals(TicketValidationStatus.INVALID, service.validateTicketByQrCode(id).getStatus());
        assertEquals(TicketValidationStatus.INVALID, service.validateTicketManually(id).getStatus());
    }
}
