package com.mobassera.tickets.controllers;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mobassera.tickets.dtos.ListPublishedEventsResponseDto;
import com.mobassera.tickets.mappers.EventMapper;
import com.mobassera.tickets.services.EventService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/published-events")
@RequiredArgsConstructor
public class PublishedEventController {

    private final EventService eventService;
    private final EventMapper eventMapper;

    @GetMapping
    public ResponseEntity<Page<ListPublishedEventsResponseDto>> listPublishedEvents(@RequestParam(required = false) String q, Pageable pageable) {
        Page<ListPublishedEventsResponseDto> responseDto;
        if (q != null && !q.trim().isEmpty()) {
            responseDto = eventService.searchPublishedEvents(q, pageable)
                    .map(eventMapper::toListPublishedEventsResponseDto);
        } else {
            responseDto = eventService.listPublishedEvents(pageable)
                    .map(eventMapper::toListPublishedEventsResponseDto);
        }
        return ResponseEntity.ok(responseDto);
    }
}
