package com.darlianemendes.events.controller;

import com.darlianemendes.events.dto.ErrorDto;
import com.darlianemendes.events.exceptions.NotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(exception = NotFoundException.class)
    public ResponseEntity<ErrorDto> handleNotFoundException(NotFoundException ex) {
        return ResponseEntity.status(404).body(new ErrorDto(ex.getMessage()));

    }
}
