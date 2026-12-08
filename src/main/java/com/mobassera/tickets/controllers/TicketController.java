package com.mobassera.tickets.controllers;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import com.mobassera.tickets.dtos.ListTicketsResponseDto;
import com.mobassera.tickets.services.TicketService;
import com.mobassera.tickets.mappers.TicketMapper;

import lombok.RequiredArgsConstructor;

@RestController 
@RequiredArgsConstructor 
@RequestMapping ("/api/v1/tickets")
public class TicketController {

    private final TicketService ticketService;
    private final TicketMapper ticketMapper;

    @GetMapping 
    public Page<ListTicketsResponseDto> listTickets(@AuthenticationPrincipal Jwt jwt, Pageable pageable) {
        return ticketService.listTicketsForUser(UUID.fromString(jwt.getSubject()), pageable)
                .map(ticketMapper::toListTicketsResponseDto);
    }


    
}
