package com.prd.bffserver.web.handler;

public class ClientNotFoundException extends RuntimeException {
  public ClientNotFoundException() {
    super("Cliente no encontrado");
  }
}
