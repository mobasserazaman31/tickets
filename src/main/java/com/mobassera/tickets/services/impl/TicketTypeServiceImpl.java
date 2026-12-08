package com.mobassera.tickets.services.impl;
import com.mobassera.tickets.repositories.UserRepository;
import com.mobassera.tickets.domain.entities.User;
import com.mobassera.tickets.enums.TicketStatus;
import com.mobassera.tickets.domain.entities.TicketType;
import com.mobassera.tickets.exceptions.UserNotFoundException;
import com.mobassera.tickets.exceptions.TicketSoldOutException;
import com.mobassera.tickets.repositories.TicketTypeRepository;
import com.mobassera.tickets.repositories.TicketRepository;
import com.mobassera.tickets.exceptions.TicketTypeNotFoundException;
import com.mobassera.tickets.services.QrCodeService;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.mobassera.tickets.domain.entities.Ticket;
import com.mobassera.tickets.services.TicketTypeService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class TicketTypeServiceImpl implements TicketTypeService {

    private final UserRepository userRepository;
    private final TicketTypeRepository ticketTypeRepository;
    private final TicketRepository ticketRepository;
    private final QrCodeService qrCodeService;

    @Override
    @Transactional 
    public Ticket purchaseTicket(UUID purchaserId, UUID ticketTypeId) {
        User user = userRepository.findById(purchaserId).orElseThrow(() -> new UserNotFoundException(String.format("User with ID '%s' was not found.", purchaserId)));
        TicketType ticketType = ticketTypeRepository.findByIdWithLock(ticketTypeId).orElseThrow(() -> new TicketTypeNotFoundException(String.format("Ticket type with ID '%s' was not found.", ticketTypeId)));
        int purchasedTickets = ticketRepository.countByTicketTypeId(ticketTypeId);
        Integer totalAvailable = ticketType.getTotalAvailable();
        if (purchasedTickets + 1 > totalAvailable) {
            throw new TicketSoldOutException(String.format("No more tickets available for ticket type with ID '%s'.", ticketTypeId));
        }

        Ticket ticket = new Ticket();
        ticket.setStatus(TicketStatus.PURCHASED);
        ticket.setTicketType(ticketType);
        ticket.setPurchaser(user);

        Ticket savedTicket = ticketRepository.save(ticket);
        qrCodeService.generateQrCode(savedTicket);

        return ticketRepository.save(savedTicket);
    }
    
}
