package com.prd.msproducto.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreditCardRequest(
     String clientUniqueCode,
     String name,
     BigDecimal balance,
     BigDecimal creditLimit,
     LocalDate cutoffDate
) {

}
