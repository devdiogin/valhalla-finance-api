package com.devdioge.valhallafinance.exception;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record ResponseError(LocalDateTime time, HttpStatus httpStatus, String message) {
}
