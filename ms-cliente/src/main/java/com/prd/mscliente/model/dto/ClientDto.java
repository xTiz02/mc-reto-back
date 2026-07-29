package com.prd.mscliente.model.dto;

import com.prd.mscliente.model.type.IdentificationType;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

public record ClientDto(
    String id,
    String uniqueCode,
    String name,
    String lastName,
    String documentNumber,
    IdentificationType identificationType
) {

}
