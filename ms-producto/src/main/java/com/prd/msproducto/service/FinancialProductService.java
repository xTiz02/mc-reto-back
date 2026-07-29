package com.prd.msproducto.service;

import com.prd.msproducto.model.dto.CreditCardRequest;
import com.prd.msproducto.model.dto.FinancialProductDto;
import com.prd.msproducto.model.dto.SavingsAccountRequest;
import com.prd.msproducto.model.entity.CreditCard;
import com.prd.msproducto.model.entity.SavingsAccount;
import com.prd.msproducto.model.mapper.FinancialProductMapper;
import com.prd.msproducto.model.type.ProductType;
import com.prd.msproducto.repo.FinancialProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class FinancialProductService {

  private final FinancialProductRepository financialProductRepository;

  public FinancialProductService(FinancialProductRepository financialProductRepository) {
    this.financialProductRepository = financialProductRepository;
  }

  public Flux<FinancialProductDto> getAllClients() {
    return financialProductRepository.findAll()
        .map(FinancialProductMapper::toDto);
  }

  public Flux<FinancialProductDto> getByClientByUniqueCode(String uniqueCode) {
    return financialProductRepository.findByClientUniqueCode(uniqueCode)
        .map(FinancialProductMapper::toDto);
  }

  public Mono<SavingsAccount> createSavingsAccount(SavingsAccountRequest request) {
    return financialProductRepository.save(FinancialProductMapper.toSavingsAccount(request))
        .cast(SavingsAccount.class);
  }

  public Mono<CreditCard> createCreditCard(CreditCardRequest request) {
    return financialProductRepository.save(FinancialProductMapper.toCreditCard(request))
        .cast(CreditCard.class);
  }

}
