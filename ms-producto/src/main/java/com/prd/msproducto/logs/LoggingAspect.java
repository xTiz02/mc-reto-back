package com.prd.msproducto.logs;

import com.prd.util.STConstants;
import java.util.Objects;
import java.util.Arrays;
import java.util.stream.Collectors;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Aspect
@Component
public class LoggingAspect {

  private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

  @Before("execution(* com.prd.msproducto.service..*(..))")
  public void logBefore(JoinPoint joinPoint) {
    String method = joinPoint.getSignature().toShortString();
    String params = Arrays.stream(joinPoint.getArgs())
        .map(String::valueOf)
        .collect(Collectors.joining(", "));

    log.info("Entrando a {} con parametros=[{}]", method, params);
  }

  @Around("execution(* com.prd.msproducto.service..*(..))")
  public Object loggServiceAround(ProceedingJoinPoint joinPoint) throws Throwable {
    String method = joinPoint.getSignature().toShortString();
    Object result = joinPoint.proceed();
    String params = Arrays.stream(joinPoint.getArgs())
        .map(String::valueOf)
        .collect(Collectors.joining(", "));
    long startTime = System.currentTimeMillis();

    if (result instanceof Mono<?> mono) {
      return mono.doOnEach(signal -> {
        String correlationId = signal.getContextView()
            .getOrDefault(STConstants.CONTEXT_KEY, "N/A");


        if (signal.isOnSubscribe()) {
          log.info("[{}] Entrando a {} con parametros=[{}]", correlationId, method, params);
        } else if (signal.isOnNext()) {
          long elapsedTime = System.currentTimeMillis() - startTime;
          log.info("[{}] {} completado en {}ms", correlationId, method, elapsedTime);
        } else if (signal.isOnError()) {
          long elapsedTime = System.currentTimeMillis() - startTime;
          log.error("[{}] Error en {} tras {}ms: {}", correlationId, method, elapsedTime,
              Objects.requireNonNull(signal.getThrowable()).getMessage());
        }
      });
    }

    if (result instanceof Flux<?> flux) {
      return flux.doOnEach(signal -> {
        String correlationId = signal.getContextView()
            .getOrDefault(STConstants.CONTEXT_KEY, "N/A");

        if (signal.isOnSubscribe()) {
          log.info("[{}] Entrando a {} con parametros=[{}]", correlationId, method, params);
        } else if (signal.isOnError()) {
          long elapsedTime = System.currentTimeMillis() - startTime;
          log.error("[{}] Error en {} tras {}ms: {}", correlationId, method, elapsedTime,
              Objects.requireNonNull(signal.getThrowable()).getMessage());
        } else if (signal.isOnComplete()) {
          long elapsedTime = System.currentTimeMillis() - startTime;
          log.info("[{}] {} completado en {}ms", correlationId, method, elapsedTime);
        }
      });
    }

    return result;
  }

  @AfterThrowing(
      pointcut = "execution(* com.prd.msproducto.service..*(..))",
      throwing = "ex"
  )
  public void logAfterThrow(JoinPoint joinPoint, Exception ex) {
    Object[] args = joinPoint.getArgs();
    String method = joinPoint.getSignature().toShortString();
    log.error("Excepcion en {} con argumentos {}: {}", method, args, ex.getMessage(), ex);
  }
}
