package com.prd.msproducto.model.dto;

import java.math.BigDecimal;

public record SavingsAccountRequest(
     String clientUniqueCode,
     String name,
     BigDecimal balance,
     BigDecimal interestRate
) {

}
