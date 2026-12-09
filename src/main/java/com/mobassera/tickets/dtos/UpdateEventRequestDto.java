package com.mobassera.tickets.dtos;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mobassera.tickets.enums.EventStatus;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEventRequestDto {

    @NotNull(message = "Event ID cannot be null")
    private UUID id;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotNull(message = "Event start cannot be null")
    private LocalDateTime start;

    @NotNull(message = "Event end cannot be null")
    private LocalDateTime end;

    @NotBlank(message = "Time zone cannot be blank")
    private String timeZone;

    @NotBlank(message = "Venue cannot be blank")
    private String venue;

    @NotNull(message = "Status cannot be null")
    private EventStatus status;

    @NotEmpty(message = "Ticket types cannot be empty")
    @Valid
    private List<UpdateTicketTypeRequestDto> ticketTypes = new ArrayList<>();

    @JsonIgnore
    @AssertTrue(message = "Event start must be before event end")
    public boolean isValidEventTimeRange() {
        return start == null || end == null || start.isBefore(end);
    }
}
