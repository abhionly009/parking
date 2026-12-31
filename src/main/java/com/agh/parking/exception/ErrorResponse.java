package com.agh.parking.exception;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public record ErrorResponse(
        HttpStatus status,
        String message,
        Instant date
) {
}
