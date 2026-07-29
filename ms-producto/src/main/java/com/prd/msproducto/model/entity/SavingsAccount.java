package com.prd.msproducto.model.entity;

import com.prd.msproducto.model.type.ProductType;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SavingsAccount extends FinancialProduct {
  private BigDecimal interestRate;

  public SavingsAccount(String id, String clientUniqueCode, String name, ProductType productType,
      BigDecimal balance, BigDecimal interestRate) {
    super(id, clientUniqueCode, name, productType, balance);
    this.interestRate = interestRate;
  }
}
