package com.prd.bffserver.service;

import com.prd.bffserver.client.ClientWebClient;
import com.prd.bffserver.client.ProductWebClient;
import com.prd.bffserver.model.dto.ClientDto;
import com.prd.bffserver.model.dto.ClientFinancialProductsDto;
import com.prd.bffserver.model.dto.FinancialProductDto;
import com.prd.bffserver.model.mapper.ClientFinancialProductsMapper;
import com.prd.bffserver.util.EncryptionUtil;
import java.util.List;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;


@Service
public class ClientFinancialProductService {

  private final ClientWebClient clientWebClient;
  private final ProductWebClient productWebClient;
  private final EncryptionUtil encryptionUtil;

  public ClientFinancialProductService(ClientWebClient clientWebClient,
      ProductWebClient productWebClient
      , EncryptionUtil encryptionUtil
  ) {
    this.clientWebClient = clientWebClient;
    this.productWebClient = productWebClient;
    this.encryptionUtil = encryptionUtil;
  }

  public Mono<ClientFinancialProductsDto> getClientWithProducts(
      String code) {
    String uniqueCode = encryptionUtil.decryption(code);
    Mono<ClientDto> clientMono = clientWebClient
        .getClient(uniqueCode);

    Mono<List<FinancialProductDto>> productsMono = productWebClient
        .getFinancialProducts(uniqueCode)
        .collectList();

    return Mono.zip(clientMono, productsMono)
        .map(tuple -> ClientFinancialProductsMapper.toClientWithProducts(tuple.getT1(),
            tuple.getT2()));
  }

}
