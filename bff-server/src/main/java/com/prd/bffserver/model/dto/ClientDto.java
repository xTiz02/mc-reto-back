package com.prd.bffserver.model.dto;

import com.prd.bffserver.model.type.IdentificationType;

public record ClientDto(
//    String uniqueCode,
    String name,
    String lastName,
    String documentNumber,
    IdentificationType identificationType
) {

}
