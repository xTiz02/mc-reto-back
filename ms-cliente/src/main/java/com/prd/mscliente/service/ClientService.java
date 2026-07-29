package com.prd.mscliente.service;

import com.prd.mscliente.model.dto.ClientDto;
import com.prd.mscliente.model.mapper.ClientMapper;
import com.prd.mscliente.repo.ClientRepository;
import com.prd.mscliente.web.handler.ClientNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@AllArgsConstructor
@Service
public class ClientService {

  private final ClientRepository clientRepository;

  public Flux<ClientDto> getAllClients() {
    return clientRepository.findAll()
        .map(ClientMapper::toDto);
  }

  public Mono<ClientDto> getClientByUniqueCode(String uniqueCode) {
    return clientRepository.findByUniqueCode(uniqueCode)
        .map(ClientMapper::toDto).switchIfEmpty(Mono.error(new ClientNotFoundException(uniqueCode)));
  }

  public Mono<ClientDto> createClient(ClientDto clientDto) {
    return clientRepository.save(ClientMapper.toEntity(clientDto))
        .map(ClientMapper::toDto);
  }

}
