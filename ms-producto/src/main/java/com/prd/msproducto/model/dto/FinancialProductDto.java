package com.prd.msproducto.model.dto;

import com.prd.msproducto.model.type.ProductType;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

public record FinancialProductDto (
   String name,
   ProductType productType,
   BigDecimal balance
){}
