package com.prd.bffserver.web.handler;

import com.prd.dto.ErrorResponseDto;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(InvalidCodeException.class)
  public Mono<ResponseEntity<ErrorResponseDto>> handleInvalidCode(InvalidCodeException ex) {
    ErrorResponseDto body = new ErrorResponseDto(
        HttpStatus.BAD_REQUEST.value(), "CODIGO_INVALIDO", ex.getMessage(), LocalDateTime.now());
    return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body));
  }

  @ExceptionHandler(ClientNotFoundException.class)
  public Mono<ResponseEntity<ErrorResponseDto>> handleClientNotFound(ClientNotFoundException ex) {
    ErrorResponseDto body = new ErrorResponseDto(
        HttpStatus.NOT_FOUND.value(), "CLIENTE_NO_ENCONTRADO", ex.getMessage(), LocalDateTime.now());
    return Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND).body(body));
  }

  @ExceptionHandler(ServiceNotAvailableException.class)
  public Mono<ResponseEntity<ErrorResponseDto>> handleServiceNotAvailable(ServiceNotAvailableException ex) {
    ErrorResponseDto body = new ErrorResponseDto(
        HttpStatus.SERVICE_UNAVAILABLE.value(), "SERVICIO_NO_DISPONIBLE", ex.getMessage(), LocalDateTime.now());
    return Mono.just(ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(body));
  }

  @ExceptionHandler(Exception.class)
  public Mono<ResponseEntity<ErrorResponseDto>> handleGeneral(Exception ex) {
    ErrorResponseDto body = new ErrorResponseDto(
        HttpStatus.INTERNAL_SERVER_ERROR.value(), "ERROR_INTERNO",
        "Ocurrio un error inesperado", LocalDateTime.now());
    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body));
  }
}
