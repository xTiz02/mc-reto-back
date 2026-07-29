package com.prd.mscliente.web.handler;

public class ClientNotFoundException extends RuntimeException {
  public ClientNotFoundException(String uniqueCode) {
    super("Cliente no encontrado con uniqueCode: " + uniqueCode);
  }
}
