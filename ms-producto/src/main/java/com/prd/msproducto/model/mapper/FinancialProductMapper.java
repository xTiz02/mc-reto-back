package com.prd.msproducto.model.mapper;

import com.prd.msproducto.model.dto.CreditCardRequest;
import com.prd.msproducto.model.dto.FinancialProductDto;
import com.prd.msproducto.model.dto.SavingsAccountRequest;
import com.prd.msproducto.model.entity.CreditCard;
import com.prd.msproducto.model.entity.FinancialProduct;
import com.prd.msproducto.model.entity.SavingsAccount;
import com.prd.msproducto.model.type.ProductType;

public class FinancialProductMapper {

  public static FinancialProductDto toDto(FinancialProduct financialProduct) {
    return new FinancialProductDto(
        financialProduct.getName(), financialProduct.getProductType(),
        financialProduct.getBalance());
  }

  public static SavingsAccount toSavingsAccount(SavingsAccountRequest savingsAccountRequest) {
    return new SavingsAccount(
        null,
        savingsAccountRequest.clientUniqueCode(),
        savingsAccountRequest.name(),
        ProductType.SAVINGS_ACCOUNT,
        savingsAccountRequest.balance(),
        savingsAccountRequest.interestRate()
    );
  }

  public static CreditCard toCreditCard(CreditCardRequest creditCardRequest) {
    return new CreditCard(
        null,
        creditCardRequest.clientUniqueCode(),
        creditCardRequest.name(),
        ProductType.CREDIT_CARD,
        creditCardRequest.balance(),
        creditCardRequest.creditLimit(),
        creditCardRequest.cutoffDate()
    );
  }

}
