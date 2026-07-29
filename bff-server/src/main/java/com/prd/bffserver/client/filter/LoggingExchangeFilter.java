package com.prd.bffserver.client.filter;

import com.prd.util.STConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ExchangeFunction;
import reactor.core.publisher.Mono;

@Component
public class LoggingExchangeFilter implements ExchangeFilterFunction {

  private static final Logger log = LoggerFactory.getLogger(LoggingExchangeFilter.class);

  @Override
  public Mono<ClientResponse> filter(ClientRequest request, ExchangeFunction next) {
      String correlationId = request.headers().getFirst(STConstants.CORRELATION_ID_HEADER);

      log.info("[{}] Enviando {} a {}", correlationId, request.method(), request.url());

      return next.exchange(request)
          .doOnNext(response ->
              log.info("[{}] Respuesta {} desde {}", correlationId, response.statusCode(), request.url()));
  }

}
