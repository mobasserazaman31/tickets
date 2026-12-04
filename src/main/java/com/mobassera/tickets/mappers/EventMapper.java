package com.mobassera.tickets.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import com.mobassera.tickets.dtos.ListEventsResponseDto;
import com.mobassera.tickets.dtos.ListEventsTicketTypeResponseDto;
import com.mobassera.tickets.dtos.GetEventDetailsReponseDto;
import com.mobassera.tickets.dtos.GetEventDetailsTicketTypeReponseDto;

import com.mobassera.tickets.domain.CreateTicketTypeRequest;
import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.domain.entities.TicketType;
import com.mobassera.tickets.dtos.CreateTicketTypeRequestDto;
import com.mobassera.tickets.dtos.CreateTicketTypeResponseDto;
import com.mobassera.tickets.domain.CreateEventRequest;
import com.mobassera.tickets.dtos.CreateEventRequestDto;
import com.mobassera.tickets.dtos.CreateEventResponseDto;

@Mapper (componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);
    CreateEventRequest fromDto(CreateEventRequestDto dto);
    CreateEventResponseDto toDto(Event event);
    CreateTicketTypeResponseDto toDto(TicketType ticketType);
    ListEventsTicketTypeResponseDto toListEventsTicketTypeResponseDto(TicketType ticketType);
    ListEventsResponseDto toListEventsResponseDto(Event event);
    GetEventDetailsReponseDto toGetEventDetailsReponseDto(Event event);
    GetEventDetailsTicketTypeReponseDto toGetEventDetailsTicketTypeReponseDto(TicketType ticketType);

    




    
}
