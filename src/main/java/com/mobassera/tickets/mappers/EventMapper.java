package com.mobassera.tickets.mappers;

import org.mapstruct.Mapper;
import com.mobassera.tickets.dtos.GetPublishedEventDetailsReponseDto;
import com.mobassera.tickets.dtos.GetPublishedEventDetailsTicketTypeReponseDto;
import com.mobassera.tickets.dtos.ListEventsResponseDto;
import com.mobassera.tickets.dtos.ListEventsTicketTypeResponseDto;
import com.mobassera.tickets.dtos.ListPublishedEventsResponseDto;
import com.mobassera.tickets.dtos.UpdateEventRequestDto;
import com.mobassera.tickets.dtos.UpdateEventResponseDto;
import com.mobassera.tickets.dtos.UpdateTicketTypeRequestDto;
import com.mobassera.tickets.dtos.UpdateTicketTypeResponseDto;
import com.mobassera.tickets.dtos.GetEventDetailsReponseDto;
import com.mobassera.tickets.dtos.GetEventDetailsTicketTypeReponseDto;

import com.mobassera.tickets.domain.CreateTicketTypeRequest;
import com.mobassera.tickets.domain.UpdateEventRequest;
import com.mobassera.tickets.domain.UpdateTicketTypeRequest;
import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.domain.entities.TicketType;
import com.mobassera.tickets.dtos.CreateTicketTypeRequestDto;
import com.mobassera.tickets.dtos.CreateTicketTypeResponseDto;
import com.mobassera.tickets.domain.CreateEventRequest;
import com.mobassera.tickets.dtos.CreateEventRequestDto;
import com.mobassera.tickets.dtos.CreateEventResponseDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

    CreateEventRequest fromDto(CreateEventRequestDto dto);

    CreateEventResponseDto toCreateEventResponseDto(Event event);

    CreateTicketTypeResponseDto toCreateTicketTypeResponseDto(TicketType ticketType);

    ListEventsTicketTypeResponseDto toListEventsTicketTypeResponseDto(TicketType ticketType);

    ListEventsResponseDto toListEventsResponseDto(Event event);

    GetEventDetailsReponseDto toGetEventDetailsReponseDto(Event event);

    GetEventDetailsTicketTypeReponseDto toGetEventDetailsTicketTypeReponseDto(TicketType ticketType);

    UpdateEventRequest fromDto(UpdateEventRequestDto dto);

    UpdateEventResponseDto toUpdateEventResponseDto(Event event);

    UpdateTicketTypeRequest fromDto(UpdateTicketTypeRequestDto dto);

    UpdateTicketTypeResponseDto toUpdateTicketTypeResponseDto(TicketType ticketType);

    ListPublishedEventsResponseDto toListPublishedEventsResponseDto(Event event);

    GetPublishedEventDetailsReponseDto toGetPublishedEventDetailsReponseDto(Event event);

    GetPublishedEventDetailsTicketTypeReponseDto toGetPublishedEventDetailsTicketTypeReponseDto(TicketType ticketType);
}
