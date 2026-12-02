package com.mobassera.tickets.domain;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

import com.mobassera.tickets.enums.EventStatus;


@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class CreateEventRequest {

    private String name;
    private LocalDateTime start;
    private LocalDateTime end;
    private LocalDateTime salesStart;
    private LocalDateTime salesEnd;
    private String venue;
    private EventStatus status; // Assuming status is a string, you may change it to an enum if needed
    private List<CreateTicketTypeRequest> ticketTypes = new ArrayList<>();
}
