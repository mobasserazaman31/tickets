package com.mobassera.tickets.controllers;
import java.util.UUID;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import com.mobassera.tickets.services.QrCodeService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;

import com.mobassera.tickets.dtos.ListTicketsResponseDto;
import com.mobassera.tickets.dtos.GetTicketDetailsResponseDto;
import com.mobassera.tickets.services.QrCodeService;
import com.mobassera.tickets.services.TicketService;
import com.mobassera.tickets.mappers.TicketMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
@RequiredArgsConstructor 
@RequestMapping ("/api/v1/tickets")
public class TicketController {

    private final TicketService ticketService;
    private final TicketMapper ticketMapper;
    private final QrCodeService qrCodeService;

    @GetMapping 
    public Page<ListTicketsResponseDto> listTickets(@AuthenticationPrincipal Jwt jwt, Pageable pageable) {
        return ticketService.listTicketsForUser(UUID.fromString(jwt.getSubject()), pageable)
                .map(ticketMapper::toListTicketsResponseDto);
    }

    @GetMapping("/{ticketId}")
    public ResponseEntity<GetTicketDetailsResponseDto> getTicketDetails(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID ticketId) {
       return ticketService.getTicketForUser(ticketId, UUID.fromString(jwt.getSubject()))
               .map(ticketMapper::toGetTicketDetailsResponseDto)
               .map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());
               
    }

    @GetMapping("/{ticketId}/qr-codes")
    public ResponseEntity<byte[]> getTicketQrCode(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID ticketId) {
        byte[] qrCodeImage = qrCodeService.getQrCodeImageForUserAndTicket(UUID.fromString(jwt.getSubject()), ticketId);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);
        headers.setContentLength(qrCodeImage.length);

        return ResponseEntity.ok().headers(headers).body(qrCodeImage);
    }
    

    
}
