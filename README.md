# Reto Técnico — Arquitectura de Microservicios (Cliente + Productos Financieros)

API que expone la información de un cliente y sus productos financieros (cuentas de ahorro, tarjetas de crédito) a partir de un `codigoUnico` cifrado, construida con Spring Boot 3 (WebFlux), OAuth2/JWT, MongoDB reactivo y un patrón **BFF**.

## Arquitectura

```
Cliente/Postman ──(JWT + codigoUnico cifrado)──► bff-server (8083)
                                                     ├──► ms-cliente  (8081, MongoDB client_db)
                                                     └──► ms-producto (8082, MongoDB product_db)
ms-auth (8080) = Authorization Server OAuth2/JWT, usado por los 3 servicios anteriores
st-common = librería compartida (DTO de error, constantes de correlación)
```

`bff-server`, `ms-cliente` y `ms-producto` son 100% reactivos (WebFlux, MongoDB reactivo) y comparten `st-common`. `ms-auth` es el Authorization Server y no depende de `st-common`.

## Módulos

| Módulo | Rol | Puerto |
|---|---|---|
| [`ms-auth`](ms-auth) | Authorization Server OAuth2 (client_credentials, JWT firmado con RSA) | 8080 |
| [`ms-cliente`](ms-cliente) | CRUD/consulta de clientes (`GET/POST /api/client`) | 8081 |
| [`ms-producto`](ms-producto) | Productos financieros por cliente (`GET/POST /api/product`) | 8082 |
| [`bff-server`](bff-server) | BFF: descifra `codigoUnico`, agrega cliente + productos (`GET /secure/client?code=`) | 8083 |
| [`st-common`](st-common) | Starter interno: `ErrorResponseDto`, constantes de correlación | — |

**Datos semilla** (`MongoDataInitializer` en `ms-cliente`/`ms-producto`): cliente `uniqueCode=595959` (Piero Rodriguez, DNI 72700917) con una cuenta de ahorros y una tarjeta de crédito.

## Flujo de la petición principal

1. Obtener JWT desde `ms-auth` (`POST /oauth2/token`, `grant_type=client_credentials`, `bff-client`/`bff-secret`).
2. Cifrar el `codigoUnico` (ej. `595959`) vía `GET /secure/encrypt/{valor}` en `bff-server`.
3. Llamar `GET /secure/client?code={codigoCifrado}` con el mismo JWT.
4. `bff-server` valida el JWT, descifra `code`, y llama en paralelo (`Mono.zip`) a `ms-cliente` y `ms-producto` propagando JWT + `X-Correlation-Id`.
5. Devuelve `ClientFinancialProductsDto`: `nombres, apellidos, tipoDocumento, numeroDocumento` + lista de productos (`tipo`, `nombre`, `saldo`).

## Seguridad y encriptación

- Los 3 microservicios de negocio actúan como *resource server* OAuth2 y validan el JWT emitido por `ms-auth` contra su `issuer-uri`. Rutas `/public/**` y Swagger son libres; el resto exige `Authorization: Bearer`.
- El `codigoUnico` se cifra en `bff-server` (`EncryptionUtil`) con **AES-256 (Jasypt)** + re-codificación **Base64 URL-safe**, para viajar seguro como query param. Clave configurable vía `app.encrypt.secret-key` (variable `ENCRYPT_SECRET_KEY` en Docker). Un código inválido lanza `400 CODIGO_INVALIDO`.

## Trazabilidad (Correlation ID)

Mecanismo manual (header + Reactor Context, sin Sleuth/Zipkin):
`RequestCorrelationFilter` lee/genera `X-Correlation-Id` en cada servicio → `LoggingAspect` (AOP) lo usa para loguear entrada/salida/errores de la capa `service` → `bff-server` lo reenvía en sus llamadas salientes a `ms-cliente`/`ms-producto`, cerrando el trazado end-to-end.

## Cómo levantar el proyecto

**Docker Compose (recomendado):**
```bash
docker-compose up --build
```
Levanta `ms-auth`, `ms-cliente`, `ms-producto`, `bff-server` y `mongo` (27017) en la red `reto-network`.

**Local (requiere Mongo en localhost:27017):**
```bash
mvn -f st-common/pom.xml clean install -DskipTests
mvn -f ms-auth/pom.xml spring-boot:run
mvn -f ms-cliente/pom.xml spring-boot:run
mvn -f ms-producto/pom.xml spring-boot:run
mvn -f bff-server/pom.xml spring-boot:run
```

## Prueba desde Postman

1. `POST http://localhost:8080/oauth2/token` — Basic Auth (`bff-client`/`bff-secret`), body `grant_type=client_credentials&scope=api.read` → `access_token`.
2. `GET http://localhost:8083/secure/encrypt/595959` con `Authorization: Bearer {access_token}` → código cifrado.
3. `GET http://localhost:8083/secure/client?code={codigoCifrado}` con el mismo bearer → respuesta agregada:
   ```json
   {
     "nombres": "Piero",
     "apellidos": "Rodriguez",
     "tipoDocumento": "DNI",
     "numeroDocumento": "72700917",
     "productosFinancieros": [
       { "tipo": "SAVINGS_ACCOUNT", "nombre": "Cuenta de Ahorros Clásica", "saldo": 1500000 },
       { "tipo": "CREDIT_CARD", "nombre": "Tarjeta Gold", "saldo": -350000 }
     ]
   }
   ```

## Swagger / OpenAPI

- `bff-server`: http://localhost:8083/swagger-ui.html
- `ms-cliente`: http://localhost:8081/swagger-ui.html
- `ms-producto`: http://localhost:8082/swagger-ui.html

## Patrones de diseño y SOLID

BFF, Repository pattern, arquitectura en capas (controller → service → repository, SRP), Chain of Responsibility (filtros `WebClient` y `WebFilter` de correlación), AOP para logging transversal (DRY), herencia de entidades (`FinancialProduct` → `SavingsAccount`/`CreditCard`), `@RestControllerAdvice` centralizado por servicio, inyección por constructor.

## Tecnologías

Java 17 · Spring Boot 3 (WebFlux, Security, Data MongoDB reactivo) · Spring Authorization Server (OAuth2/JWT/RSA) · AOP · Lombok · Jasypt (AES-256) · springdoc-openapi (Swagger) · JUnit 5 + Mockito + Reactor `StepVerifier` · Docker/Docker Compose · Logback.

## Notas conocidas

- `ms-auth` usa Spring Boot 4.1.0 + Spring MVC (resto: 3.5.16 + WebFlux), ya que solo actúa como Authorization Server.
- Los `EXPOSE` de los Dockerfile de `ms-cliente`/`ms-producto` están intercambiados entre sí (sin impacto: `docker-compose.yml` fija los puertos explícitamente).
- Claves RSA de `ms-auth` y registro del cliente OAuth2 son en memoria (efímeros) — válido para el alcance de este reto.
- El mapeo Entity↔DTO se hace con clases estáticas manuales, no con MapStruct.
