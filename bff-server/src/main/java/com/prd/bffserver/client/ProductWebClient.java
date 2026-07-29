package com.prd.bffserver.client;

import com.prd.bffserver.model.dto.FinancialProductDto;
import com.prd.bffserver.web.handler.ServiceNotAvailableException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class ProductWebClient {

  private final WebClient webClient;

  public ProductWebClient(
      @Value("${services.ms-producto.url}") String baseUrl,
      WebClient.Builder webClientBuilder) {
    this.webClient = webClientBuilder
        .baseUrl(baseUrl)
        .build();
  }

  public Flux<FinancialProductDto> getFinancialProducts(String uniqueCode) {
    return webClient.get()
        .uri("/api/product/{uniqueCode}", uniqueCode)
        .retrieve()
        .onStatus(HttpStatusCode::is5xxServerError,
            response -> Mono.error(new ServiceNotAvailableException("ms-producto")))
        .bodyToFlux(FinancialProductDto.class);

  }
}
