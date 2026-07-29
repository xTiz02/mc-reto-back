package com.prd.msproducto.repo;

import com.prd.msproducto.model.entity.FinancialProduct;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface FinancialProductRepository extends ReactiveMongoRepository<FinancialProduct, String> {
  Flux<FinancialProduct> findByClientUniqueCode(String clientUniqueCode);
}
