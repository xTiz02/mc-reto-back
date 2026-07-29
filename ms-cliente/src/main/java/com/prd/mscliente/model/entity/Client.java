package com.prd.mscliente.model.entity;

import com.prd.mscliente.model.type.IdentificationType;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document
public class Client {
  @MongoId
  private String id;
  @Indexed(unique = true)
  private String uniqueCode;
  private String name;
  private String lastName;
  private String documentNumber;
  private IdentificationType identificationType;
}
