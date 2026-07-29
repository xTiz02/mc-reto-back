package com.prd.bffserver.model.mapper;

import com.prd.bffserver.model.dto.ClientDto;
import com.prd.bffserver.model.dto.ClientFinancialProductsDto;
import com.prd.bffserver.model.dto.FinancialProductDto;
import java.util.List;

public class ClientFinancialProductsMapper {

  public static ClientFinancialProductsDto toClientWithProducts(ClientDto clientDto, List<FinancialProductDto> financialProducts) {
    return new ClientFinancialProductsDto(
//        clientDto.uniqueCode(),
        clientDto.name(),
        clientDto.lastName(),
        clientDto.documentNumber(),
        clientDto.identificationType().name(),
        financialProducts
    );
  }
}
