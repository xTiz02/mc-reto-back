package com.prd.mscliente.web.controller;

import com.prd.mscliente.model.dto.ClientDto;
import com.prd.mscliente.service.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@Tag(name = "Cliente", description = "Información de clientes")
public class ClientController {

  private final ClientService clientService;

  public ClientController(ClientService clientService) {
    this.clientService = clientService;
  }

  @Operation(
      summary = "Obtiene un cliente por su código único",
      description = "Retorna nombres, apellidos, tipo y número de documento del cliente"
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Cliente encontrado",
          content = @Content(schema = @Schema(implementation = ClientDto.class))),
      @ApiResponse(responseCode = "404", description = "Cliente no encontrado", content = @Content)
  })
  @GetMapping("/api/client/{uniqueCode}")
  public Mono<ClientDto> getClient(@PathVariable String uniqueCode) {
    return clientService.getClientByUniqueCode(uniqueCode);
  }

  @PostMapping("/api/client")
  public Mono<ClientDto> createClient(@RequestBody ClientDto clientDto) {
    return clientService.createClient(clientDto);
  }

  @GetMapping("/api/client/all")
  public Flux<ClientDto> getAllClients() {
    return clientService.getAllClients();
  }

}
