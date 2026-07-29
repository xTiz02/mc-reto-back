package com.prd.msproducto.config;

import com.prd.msproducto.model.entity.CreditCard;
import com.prd.msproducto.model.entity.SavingsAccount;
import com.prd.msproducto.model.type.ProductType;
import com.prd.msproducto.repo.FinancialProductRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;

@Configuration
public class MongoDataInitializer {
  @Bean
  public CommandLineRunner initData(FinancialProductRepository repository) {
    return args -> {

      SavingsAccount account1 = new SavingsAccount(
          null,
          "595959",
          "Cuenta de Ahorros Clásica",
          ProductType.SAVINGS_ACCOUNT,
          new BigDecimal("1500000"),
          new BigDecimal("0.02")
      );

      CreditCard card1 = new CreditCard(
          null,
          "595959",
          "Tarjeta Gold",
          ProductType.CREDIT_CARD,
          new BigDecimal("-350000"),
          new BigDecimal("5000000"),
          LocalDate.of(2026, 7, 20)
      );

      repository.deleteAll()
          .thenMany(
              Flux.just(account1, card1)
                  .flatMap(repository::save)
          )
          .blockLast();

      System.out.println("Base de datos MongoDB inicializada con datos de prueba.");
    };
  }
}
