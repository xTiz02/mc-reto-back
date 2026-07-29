package com.prd.bffserver.web.handler;

public class InvalidCodeException extends RuntimeException{
  public InvalidCodeException(String message) {
    super(message);
  }
}
