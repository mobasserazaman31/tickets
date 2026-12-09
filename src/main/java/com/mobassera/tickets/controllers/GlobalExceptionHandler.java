package com.mobassera.tickets.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import com.mobassera.tickets.dtos.ErrorDto;
import com.mobassera.tickets.exceptions.UserNotFoundException;
import com.mobassera.tickets.exceptions.TicketTypeNotFoundException;
import com.mobassera.tickets.exceptions.EventNotFoundException;
import com.mobassera.tickets.exceptions.EventUpdateException;
import com.mobassera.tickets.exceptions.InvalidEventTimeException;
import com.mobassera.tickets.exceptions.QrCodeGenerationException;
import com.mobassera.tickets.exceptions.QrCodeNotFoundException;
import com.mobassera.tickets.exceptions.TicketSoldOutException;
import com.mobassera.tickets.exceptions.TicketNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidEventTimeException.class)
    public ResponseEntity<ErrorDto> handleInvalidEventTimeException(InvalidEventTimeException ex) {
        log.warn("Invalid event time: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorDto(ex.getMessage()));
    }

    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ErrorDto> handleTicketNotFoundException(TicketNotFoundException ex) {
        log.error("Ticket not found: {}", ex);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto("Ticket not found."));
    }

    @ExceptionHandler(TicketSoldOutException.class)
    public ResponseEntity<ErrorDto> handleTicketSoldOutException(TicketSoldOutException ex) {
        log.error("Ticket sold out: {}", ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorDto("Tickets are sold out for this ticket type.."));
    }


    @ExceptionHandler(QrCodeNotFoundException.class)
    public ResponseEntity<ErrorDto> handleQrCodeNotFoundException(QrCodeNotFoundException ex) {
        log.error("QR code not found: {}", ex);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto("QR code not found."));
    }

    @ExceptionHandler (QrCodeGenerationException.class)
    public ResponseEntity<ErrorDto> handleQrCodeGenerationException(QrCodeGenerationException ex) {
        log.error("QR code generation failed: {}", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorDto("QR code generation failed."));
    }

    @ExceptionHandler(EventUpdateException.class)
    public ResponseEntity<ErrorDto> handleEventUpdateException(EventUpdateException ex) {
        log.error("Event update failed: {}", ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorDto("Event update failed."));
    }

    @ExceptionHandler(TicketTypeNotFoundException.class)
    public ResponseEntity<ErrorDto> handleTicketTypeNotFoundException(TicketTypeNotFoundException ex) {
        log.error("Ticket type not found: {}", ex);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto("Ticket type not found."));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDto> handleUserNotFoundException(UserNotFoundException ex) {
        log.error("User not found: {}", ex);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto("User not found."));
    }

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ErrorDto> handleEventNotFoundException(EventNotFoundException ex) {
        log.error("Event not found: {}", ex);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto("Event not found."));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        log.error("Method argument not valid: {}", ex);
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                .orElse("Invalid method argument.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorDto(errorMessage));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleException(Exception ex) {
        log.error("An error occurred: {}", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorDto("An unexpected error occurred."));
    }
}
