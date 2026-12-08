package com.mobassera.tickets.mappers;

import org.mapstruct.ReportingPolicy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import com.mobassera.tickets.dtos.TicketValidationResponseDto;
import com.mobassera.tickets.domain.entities.TicketValidation;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TicketValidationMapper {


    @Mapping(source = "ticket.id", target = "ticketId")
    @Mapping (source = "status", target = "validationStatus")
    TicketValidationResponseDto toResponseDto(TicketValidation ticketValidation);
    
}
