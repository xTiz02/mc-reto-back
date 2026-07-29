package com.prd.msproducto.model.entity;

import com.prd.msproducto.model.type.ProductType;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreditCard extends FinancialProduct {
  private BigDecimal creditLimit;
  private LocalDate cutoffDate;

  public CreditCard(String id, String clientUniqueCode, String name, ProductType productType,
      BigDecimal balance, BigDecimal creditLimit, LocalDate cutoffDate) {
    super(id, clientUniqueCode, name, productType, balance);
    this.creditLimit = creditLimit;
    this.cutoffDate = cutoffDate;
  }
}
