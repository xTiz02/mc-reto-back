package com.prd.msproducto.model.entity;

import com.prd.msproducto.model.type.ProductType;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document
public abstract class FinancialProduct {
  @MongoId
  private String id;
  @Indexed
  private String clientUniqueCode;
  private String name;
  private ProductType productType;
  private BigDecimal balance;
}
