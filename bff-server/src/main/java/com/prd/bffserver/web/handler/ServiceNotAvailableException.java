package com.prd.bffserver.web.handler;

public class ServiceNotAvailableException extends RuntimeException{
  public ServiceNotAvailableException(String servicio) {
    super("Servicio no disponible: " + servicio);
  }
}
