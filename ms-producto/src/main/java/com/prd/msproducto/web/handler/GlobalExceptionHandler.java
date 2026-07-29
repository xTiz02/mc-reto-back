package com.prd.msproducto.web.handler;

import com.prd.dto.ErrorResponseDto;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(Exception.class)
  public Mono<ResponseEntity<ErrorResponseDto>> handleGenericException(Exception ex) {
    ErrorResponseDto body = new ErrorResponseDto(500, "ERROR_INTERNO_DEL_SERVIDOR", ex.getMessage(), LocalDateTime.now());
    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body));
  }
}
