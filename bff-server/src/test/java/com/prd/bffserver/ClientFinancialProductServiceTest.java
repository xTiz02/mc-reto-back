package com.prd.bffserver;

import static org.mockito.Mockito.when;

import com.prd.bffserver.client.ClientWebClient;
import com.prd.bffserver.client.ProductWebClient;
import com.prd.bffserver.model.dto.ClientDto;
import com.prd.bffserver.model.dto.FinancialProductDto;
import com.prd.bffserver.model.type.IdentificationType;
import com.prd.bffserver.model.type.ProductType;
import com.prd.bffserver.service.ClientFinancialProductService;
import com.prd.bffserver.util.EncryptionUtil;
import com.prd.bffserver.web.handler.ClientNotFoundException;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@ExtendWith(MockitoExtension.class)
public class ClientFinancialProductServiceTest {

  @Mock
  private ClientWebClient clientWebClient;

  @Mock
  private ProductWebClient productWebClient;

  @Mock
  private EncryptionUtil encryptionUtil;

  @InjectMocks
  private ClientFinancialProductService service;

  @Test
  void getClientWithProducts() {
    String encryptCode = "Xk29fA1mQpR7z";
    String uniqueCode = "595961";

    ClientDto clientDto = new ClientDto("Piero", "Rodriguez", "72700917", IdentificationType.DNI);
    FinancialProductDto productDto = new FinancialProductDto("Cuenta Clasica", ProductType.CHECKING_ACCOUNT, BigDecimal.valueOf(500000));

    when(encryptionUtil.decryption(encryptCode)).thenReturn(uniqueCode);
    when(clientWebClient.getClient(uniqueCode)).thenReturn(Mono.just(clientDto));
    when(productWebClient.getFinancialProducts(uniqueCode)).thenReturn(Flux.just(productDto));

    StepVerifier.create(service.getClientWithProducts(encryptCode))
        .expectNextMatches(result ->
            result.name().equals("Piero") &&
                result.financialProducts().size() == 1 &&
                result.financialProducts().get(0).name().equals("Cuenta Clasica")
        )
        .verifyComplete();
  }


  @Test
  void getClientWithProducts_clientNotFound() {
    String encryptCode = "Xk29fA1mQpR7z";
    String uniqueCode = "000000";

    when(encryptionUtil.decryption(encryptCode)).thenReturn(uniqueCode);
    when(clientWebClient.getClient(uniqueCode))
        .thenReturn(Mono.error(new ClientNotFoundException()));
    when(productWebClient.getFinancialProducts(uniqueCode)).thenReturn(Flux.empty());

    StepVerifier.create(service.getClientWithProducts(encryptCode))
        .expectError(ClientNotFoundException.class)
        .verify();
  }

  @Test
  void getClientWithProducts_noProducts() {
    String encryptCode = "Xk29fA1mQpR7z";
    String uniqueCode = "595961";
    ClientDto clientDto = new ClientDto("Ana", "Gómez", "987654321", IdentificationType.DNI);

    when(encryptionUtil.decryption(encryptCode)).thenReturn(uniqueCode);
    when(clientWebClient.getClient(uniqueCode)).thenReturn(Mono.just(clientDto));
    when(productWebClient.getFinancialProducts(uniqueCode)).thenReturn(Flux.empty());

    StepVerifier.create(service.getClientWithProducts(encryptCode))
        .expectNextMatches(result -> result.financialProducts().isEmpty())
        .verifyComplete();
  }
}
