package com.mobassera.tickets.services.impl;

import org.springframework.stereotype.Service;
import com.mobassera.tickets.services.TicketService;
import com.mobassera.tickets.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

import com.mobassera.tickets.domain.entities.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;
import java.util.Optional;

@Service 
@RequiredArgsConstructor 
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    @Override 
    public Page<Ticket> listTicketsForUser(UUID purchaserId, Pageable pageable) {
        return ticketRepository.findByPurchaserId(purchaserId, pageable);
    }
    @Override
    public Optional<Ticket> getTicketForUser(UUID ticketId, UUID purchaserId) {
        return ticketRepository.findByIdAndPurchaserId(ticketId, purchaserId);
    }
}
