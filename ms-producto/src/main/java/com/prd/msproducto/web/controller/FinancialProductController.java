package com.prd.msproducto.web.controller;

import com.prd.msproducto.model.dto.CreditCardRequest;
import com.prd.msproducto.model.dto.FinancialProductDto;
import com.prd.msproducto.model.dto.SavingsAccountRequest;
import com.prd.msproducto.model.entity.CreditCard;
import com.prd.msproducto.model.entity.FinancialProduct;
import com.prd.msproducto.model.entity.SavingsAccount;
import com.prd.msproducto.service.FinancialProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@Tag(name = "Productos Financieros", description = "Operaciones relacionadas con productos financieros")
public class FinancialProductController {

  private final FinancialProductService financialProductService;

  public FinancialProductController(FinancialProductService financialProductService) {
    this.financialProductService = financialProductService;
  }

  @GetMapping("/public/check")
  public String check() {
    return "ms-product OK";
  }

  @Operation(
      summary = "Obtiene productos financieros por código único del cliente",
      description = "Recibe el código único del cliente y retorna información de sus productos financieros"
  )
  @Parameter(name = "uniqueCode", description = "Código único del cliente", required = true)
  @GetMapping("/api/product/{uniqueCode}")
  public Flux<FinancialProductDto> getFinancialProductDetailByClient(@PathVariable String uniqueCode) {
    return financialProductService.getByClientByUniqueCode(uniqueCode);
  }

  @GetMapping("/api/product/all")
  public Flux<FinancialProductDto> getAllClients() {
    return financialProductService.getAllClients();
  }

  @PostMapping("/api/product/savings-accounts")
  public Mono<SavingsAccount> createSavingsAccount(@RequestBody SavingsAccountRequest request) {
    return financialProductService.createSavingsAccount(request);
  }

  @PostMapping("/api/product/credit-cards")
  public Mono<CreditCard> createCreditCard(@RequestBody CreditCardRequest request) {
    return financialProductService.createCreditCard(request);
  }
}
