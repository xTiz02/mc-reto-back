package com.prd.bffserver.config;

import static com.prd.util.STConstants.CONTEXT_KEY;
import static com.prd.util.STConstants.CORRELATION_ID_HEADER;

import java.util.UUID;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;

@Configuration
public class RequestCorrelationFilter
    implements WebFilter
{

  @Override
  public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {

    String correlationId = exchange.getRequest().getHeaders().getFirst(CORRELATION_ID_HEADER);

    if (correlationId == null || correlationId.isEmpty()) {
      correlationId = UUID.randomUUID().toString();
    }

    exchange.getResponse().getHeaders().add(CORRELATION_ID_HEADER, correlationId);

    return chain.filter(exchange)
        .contextWrite(Context.of(CONTEXT_KEY, correlationId));
  }
}
