package com.mobassera.tickets.dtos;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.mobassera.tickets.dtos.GetEventDetailsTicketTypeReponseDto;
import com.mobassera.tickets.enums.EventStatus;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class GetEventDetailsReponseDto {

    private UUID id;
    private String name;
    private LocalDateTime start;
    private LocalDateTime end;
    private LocalDateTime salesStart;
    private LocalDateTime salesEnd;
    private String venue;
    private EventStatus status;
    List<GetEventDetailsTicketTypeReponseDto> ticketTypes = new ArrayList<>();
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    
}
