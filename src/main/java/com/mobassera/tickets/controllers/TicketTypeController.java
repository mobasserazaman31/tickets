package com.mobassera.tickets.controllers;
import com.mobassera.tickets.services.TicketTypeService;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@RestController 
@RequiredArgsConstructor 
@RequestMapping("api/v1/events/{eventId}/ticket-types")
public class TicketTypeController {

    private final TicketTypeService ticketTypeService;

    @PostMapping("/{ticketTypeId}/tickets")
    public ResponseEntity<Void> purchaseTicket(@AuthenticationPrincipal Jwt jwt, @PathVariable("eventId") UUID eventId, @PathVariable("ticketTypeId") UUID ticketTypeId) {
        UUID purchaserId = UUID.fromString(jwt.getSubject());
        ticketTypeService.purchaseTicket(purchaserId, ticketTypeId);
        
        return ResponseEntity.noContent().build();
    }
    
    
}
