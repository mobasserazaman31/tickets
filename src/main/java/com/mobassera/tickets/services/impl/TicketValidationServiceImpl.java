package com.mobassera.tickets.services.impl;

import com.mobassera.tickets.services.TicketValidationService;
import com.mobassera.tickets.repositories.QrCodeRepository;
import com.mobassera.tickets.repositories.TicketRepository;
import com.mobassera.tickets.repositories.TicketValidationRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import com.mobassera.tickets.domain.entities.QrCode;
import com.mobassera.tickets.domain.entities.Ticket;
import com.mobassera.tickets.domain.entities.TicketValidation;
import com.mobassera.tickets.enums.TicketValidationMethod;
import com.mobassera.tickets.enums.TicketValidationStatus;
import com.mobassera.tickets.exceptions.QrCodeNotFoundException;
import com.mobassera.tickets.exceptions.TicketNotFoundException;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketValidationServiceImpl implements TicketValidationService {

    private final QrCodeRepository qrCodeRepository;
    private final TicketRepository ticketRepository;
    private final TicketValidationRepository ticketValidationRepository;
    private final Clock clock;

    @Override
    public TicketValidation validateTicketByQrCode(UUID qrCodeId) {
        QrCode qrCode = qrCodeRepository.findById(qrCodeId).orElseThrow(
                () -> new QrCodeNotFoundException((String.format("QR Code with ID %s not found", qrCodeId))));
        Ticket ticket = qrCode.getTicket();
        return validateTicket(ticket, TicketValidationMethod.QR_CODE);
    }

    @Override
    public TicketValidation validateTicketManually(UUID ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(
                () -> new TicketNotFoundException((String.format("Ticket with ID %s not found", ticketId))));
        return validateTicket(ticket, TicketValidationMethod.MANUAL);
    }

    private TicketValidation validateTicket(Ticket ticket, TicketValidationMethod validationMethod){
        TicketValidation ticketValidation = new TicketValidation();
        ticketValidation.setTicket(ticket);
        ticketValidation.setValidationMethod(validationMethod);

        if (!Instant.now(clock).isBefore(ticket.getTicketType().getEvent().getEnd())) {
            ticketValidation.setStatus(TicketValidationStatus.EXPIRED);
            return ticketValidationRepository.save(ticketValidation);
        }

        /**
         * The logic checks whether the ticket has already been successfully validated:
         * 
         * ticket.getValidations().stream() looks through the ticket’s validation
         * records.
         * .filter(...) keeps only records whose status is VALID.
         * .findFirst() checks whether at least one such record exists.
         * .map(v -> TicketValidationStatus.INVALID) returns INVALID if one is found.
         * .orElse(TicketValidationStatus.VALID) returns VALID if none is found.
         * In short:
         * 
         * 
         * The apparent intent is to reject a ticket that has already been used. This
         * code only calculates the status; it doesn’t itself save a validation record.
         */

        TicketValidationStatus ticketValidationStatus = ticket.getValidations().stream()
                .filter(v -> TicketValidationStatus.VALID.equals(v.getStatus())).findFirst()
                .map(v -> TicketValidationStatus.INVALID).orElse(TicketValidationStatus.VALID);
        ticketValidation.setStatus(ticketValidationStatus);

        return ticketValidationRepository.save(ticketValidation);

    }
}
