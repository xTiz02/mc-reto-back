package com.prd.bffserver.client.filter;

import com.prd.util.STConstants;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ExchangeFunction;
import reactor.core.publisher.Mono;

@Component
public class CorrelationIdExchangeFilter implements ExchangeFilterFunction {

  @Override
  public Mono<ClientResponse> filter(ClientRequest request, ExchangeFunction next) {
    return Mono.deferContextual(ctx -> {
      String correlationId = ctx.getOrDefault(
          STConstants.CONTEXT_KEY, "N/A");

      ClientRequest requestConHeader = ClientRequest.from(request)
          .header(STConstants.CORRELATION_ID_HEADER, correlationId)
          .build();

      return next.exchange(requestConHeader);
    });
  }
}
