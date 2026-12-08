package com.mobassera.tickets.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

import com.mobassera.tickets.domain.entities.TicketValidation;
import com.mobassera.tickets.dtos.TicketValidationRequestDto;

import com.mobassera.tickets.mappers.TicketValidationMapper;
import com.mobassera.tickets.services.TicketValidationService;
import com.mobassera.tickets.dtos.TicketValidationResponseDto;
import com.mobassera.tickets.enums.TicketValidationMethod;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/ticket-validation")
@RequiredArgsConstructor
public class TicketValidationController {

    private final TicketValidationService ticketValidationService;
    private final TicketValidationMapper ticketValidationMapper;

    @PostMapping
    public ResponseEntity<TicketValidationResponseDto> validateTicket(@RequestBody TicketValidationRequestDto request) {
        TicketValidationMethod method = request.getValidationMethod();
        TicketValidation ticketValidation;
        if (TicketValidationMethod.MANUAL.equals(method)) {
            ticketValidation = ticketValidationService.validateTicketManually(request.getId());
        } else {
            ticketValidation = ticketValidationService.validateTicketByQrCode(request.getId());
        }
        return ResponseEntity.ok(ticketValidationMapper.toResponseDto(ticketValidation));
    }

}
