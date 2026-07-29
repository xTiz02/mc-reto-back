package com.prd.mscliente.model.mapper;

import com.prd.mscliente.model.dto.ClientDto;
import com.prd.mscliente.model.entity.Client;

public class ClientMapper {

  public static ClientDto toDto(Client client) {
    return new ClientDto(client.getId(), client.getUniqueCode(), client.getName(),
        client.getLastName(),
        client.getDocumentNumber(), client.getIdentificationType());
  }

  public static Client toEntity(ClientDto clientDto) {
    Client client = new Client();
    client.setId(clientDto.id());
    client.setUniqueCode(clientDto.uniqueCode());
    client.setName(clientDto.name());
    client.setLastName(clientDto.lastName());
    client.setDocumentNumber(clientDto.documentNumber());
    client.setIdentificationType(clientDto.identificationType());
    return client;
  }

}
