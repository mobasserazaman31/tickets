package com.mobassera.tickets.dtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mobassera.tickets.enums.EventStatus;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEventRequestDto {

    @NotBlank(message = "Name cannot be blank")
    private String name;
    
    private LocalDateTime start;
    private LocalDateTime end;

    @NotBlank(message = "Venue cannot be blank")
    private String venue;

    @NotNull(message = "Status cannot be null")
    private EventStatus status;

    @NotEmpty(message = "Ticket types cannot be empty")
    @Valid 
    private List<CreateTicketTypeRequestDto> ticketTypes = new ArrayList<>();

    @JsonIgnore
    @AssertTrue (message = "Published events must have start and end")
    public boolean isValidPublishedEvent() {
        if (status == EventStatus.PUBLISHED) {
            return start != null && end != null;
        }
        return true;
    }





}