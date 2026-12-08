package com.mobassera.tickets.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import com.mobassera.tickets.dtos.GetTicketDetailsResponseDto;
import com.mobassera.tickets.dtos.ListTicketsTicketTypeResponseDto;
import com.mobassera.tickets.dtos.ListTicketsResponseDto;
import com.mobassera.tickets.domain.entities.Ticket;
import com.mobassera.tickets.domain.entities.TicketType;

@Mapper (componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface TicketMapper {

    ListTicketsTicketTypeResponseDto toListTicketsTicketTypeResponseDto(TicketType ticketType);

    ListTicketsResponseDto toListTicketsResponseDto(Ticket ticket);

    @Mapping(source = "ticket.ticketType.price", target = "price")
    @Mapping(source = "ticket.ticketType.description", target = "description")
    @Mapping(source = "ticket.ticketType.event.name", target = "eventName")
    @Mapping(source = "ticket.ticketType.event.venue", target = "eventVenue")
    @Mapping(source = "ticket.ticketType.event.start", target = "eventStart")
    @Mapping(source = "ticket.ticketType.event.end", target = "eventEnd")
    GetTicketDetailsResponseDto toGetTicketDetailsResponseDto(Ticket ticket);
    
}
