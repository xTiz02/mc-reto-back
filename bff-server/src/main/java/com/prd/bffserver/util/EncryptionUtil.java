package com.prd.bffserver.util;

import com.prd.bffserver.web.handler.InvalidCodeException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.jasypt.util.text.AES256TextEncryptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EncryptionUtil {

  private final AES256TextEncryptor encryptor;

  public EncryptionUtil(@Value("${app.encrypt.secret-key}") String secretKey) {
    this.encryptor = new AES256TextEncryptor();
    this.encryptor.setPassword(secretKey);
  }

  public String encryption(String text) {
    String codeBase64 = encryptor.encrypt(text);
    return Base64.getUrlEncoder().withoutPadding()
        .encodeToString(codeBase64.getBytes(StandardCharsets.UTF_8));
  }

  public String decryption(String text) {
    try {
      String codeBase64 = new String(
          Base64.getUrlDecoder().decode(text), StandardCharsets.UTF_8);
      return encryptor.decrypt(codeBase64);
    } catch (Exception ex) {
      throw new InvalidCodeException("El codigo no es valido");
    }
  }

}
