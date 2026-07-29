package com.prd.bffserver.client;

import com.prd.bffserver.model.dto.ClientDto;
import com.prd.bffserver.web.handler.ClientNotFoundException;
import com.prd.bffserver.web.handler.ServiceNotAvailableException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ClientWebClient {

  private final WebClient webClient;

  public ClientWebClient(
      @Value("${services.ms-cliente.url}") String baseUrl,
      WebClient.Builder webClientBuilder) {
    this.webClient = webClientBuilder
        .baseUrl(baseUrl)
        .build();
  }

  public Mono<ClientDto> getClient(String uniqueCode) {
    return webClient.get()
        .uri("/api/client/{uniqueCode}", uniqueCode)
        .retrieve()
        .onStatus(HttpStatusCode::is4xxClientError,
            response -> Mono.error(new ClientNotFoundException()))
        .onStatus(HttpStatusCode::is5xxServerError,
            response -> Mono.error(new ServiceNotAvailableException("ms-cliente")))
        .bodyToMono(ClientDto.class);
  }
}
