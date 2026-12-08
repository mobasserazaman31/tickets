package com.mobassera.tickets.mappers;

import org.mapstruct.Mapper;
import com.mobassera.tickets.dtos.ListTicketsTicketTypeResponseDto;
import com.mobassera.tickets.dtos.ListTicketsResponseDto;
import com.mobassera.tickets.domain.entities.Ticket;
import com.mobassera.tickets.domain.entities.TicketType;

@Mapper (componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface TicketMapper {

    ListTicketsTicketTypeResponseDto toListTicketsTicketTypeResponseDto(TicketType ticketType);

    ListTicketsResponseDto toListTicketsResponseDto(Ticket ticket);
    
}
