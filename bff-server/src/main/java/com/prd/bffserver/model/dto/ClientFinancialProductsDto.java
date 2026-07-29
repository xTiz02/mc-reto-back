package com.prd.bffserver.model.dto;

import java.util.List;

public record ClientFinancialProductsDto(
//    String uniqueCode,
    String name,
    String lastName,
    String documentNumber,
    String identificationType,
    List<FinancialProductDto> financialProducts
) {

}
