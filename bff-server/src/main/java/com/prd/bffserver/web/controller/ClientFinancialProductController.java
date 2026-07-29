package com.prd.bffserver.web.controller;

import com.prd.bffserver.model.dto.ClientFinancialProductsDto;
import com.prd.bffserver.service.ClientFinancialProductService;
import com.prd.bffserver.util.EncryptionUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@Tag(name = "Productos Financieros", description = "Operaciones relacionadas con clientes y sus productos financieros")
public class ClientFinancialProductController {

  private final ClientFinancialProductService service;
  private final EncryptionUtil encryptionUtil;

  public ClientFinancialProductController(ClientFinancialProductService service,
      EncryptionUtil encryptionUtil) {
    this.service = service;
    this.encryptionUtil = encryptionUtil;
  }

  @GetMapping("/public/check")
  public String check() {
    return "BFF Server is running!";
  }


  @Operation(
      summary = "Obtiene cliente y sus productos financieros",
      description = "Recibe el código único ENCRIPTADO " +
          "y retorna información del cliente junto con sus productos financieros"
  )
  @Parameter(name = "code", description = "Código único del cliente, encriptado", required = true)
  @GetMapping("/secure/client")
  public Mono<ResponseEntity<ClientFinancialProductsDto>> getClientWithProducts(
      @RequestParam String code) {

    return service.getClientWithProducts(code)
        .map(ResponseEntity::ok);
  }

  @GetMapping("/secure/encrypt/{valor}")
  public Mono<String> encrypt(@PathVariable String valor) {
    return Mono.just(encryptionUtil.encryption(valor));
  }

}
