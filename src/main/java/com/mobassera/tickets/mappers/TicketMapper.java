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

    @Mapping(source = "event.name", target = "eventName")
    ListTicketsTicketTypeResponseDto toListTicketsTicketTypeResponseDto(TicketType ticketType);


    ListTicketsResponseDto toListTicketsResponseDto(Ticket ticket);

    @Mapping(source = "ticketType.price", target = "price")
    @Mapping(source = "ticketType.description", target = "description")
    @Mapping(source = "ticketType.event.name", target = "eventName")
    @Mapping(source = "ticketType.event.venue", target = "eventVenue")
    @Mapping(source = "ticketType.event.start", target = "eventStart")
    @Mapping(source = "ticketType.event.end", target = "eventEnd")
    @Mapping(source = "ticketType.event.timeZone", target = "eventTimeZone")
    GetTicketDetailsResponseDto toGetTicketDetailsResponseDto(Ticket ticket);
    
}
