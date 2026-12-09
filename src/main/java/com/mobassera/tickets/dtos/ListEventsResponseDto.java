package com.mobassera.tickets.dtos;
import java.time.Instant;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

import com.mobassera.tickets.enums.EventStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor 
@NoArgsConstructor 
@Data 
public class ListEventsResponseDto {

    private UUID id;
    private String name;
    private Instant start;
    private Instant end;
    private String timeZone;
    private String venue;
    private EventStatus status;
    private List<ListEventsTicketTypeResponseDto> ticketTypes = new ArrayList<>();
}
