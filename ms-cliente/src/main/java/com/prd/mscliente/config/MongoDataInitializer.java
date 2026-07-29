package com.prd.mscliente.config;

import com.prd.mscliente.model.entity.Client;
import com.prd.mscliente.model.type.IdentificationType;
import com.prd.mscliente.repo.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;

@Configuration
public class MongoDataInitializer {
  @Bean
  public CommandLineRunner initData(ClientRepository repository) {
    return args -> {

      Client account1 = new Client(
        null,
          "595959",
          "Piero",
          "Rodriguez",
          "72700917",
          IdentificationType.DNI
      );

      repository.deleteAll()
          .thenMany(
              Flux.just(account1)
                  .flatMap(repository::save)
          )
          .blockLast();

      System.out.println("Base de datos MongoDB inicializada con datos de prueba.");
    };
  }
}
