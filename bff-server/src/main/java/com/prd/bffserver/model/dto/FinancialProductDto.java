package com.prd.bffserver.model.dto;

import com.prd.bffserver.model.type.ProductType;
import java.math.BigDecimal;
import java.time.LocalDate;

public record FinancialProductDto(
    String name,
    ProductType productType,
    BigDecimal balance
) {

}
