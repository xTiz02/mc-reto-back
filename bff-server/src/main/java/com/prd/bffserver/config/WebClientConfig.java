package com.prd.bffserver.config;

import com.prd.bffserver.client.filter.AuthTokenExchangeFilter;
import com.prd.bffserver.client.filter.CorrelationIdExchangeFilter;
import com.prd.bffserver.client.filter.LoggingExchangeFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

  @Bean
  public WebClient.Builder webClientBuilder(
      AuthTokenExchangeFilter authTokenExchangeFilter, LoggingExchangeFilter loggingFilter,
      CorrelationIdExchangeFilter correlationIdFilter) {
    return WebClient.builder().filter(authTokenExchangeFilter).filter(correlationIdFilter)
        .filter(loggingFilter);
  }
}
