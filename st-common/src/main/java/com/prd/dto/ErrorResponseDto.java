package com.prd.dto;

import java.time.LocalDateTime;

public record ErrorResponseDto(
    int status,
    String code,
    String msg,
    LocalDateTime timestamp
) {

}
