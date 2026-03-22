package tn.esprit.user_service.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // ===== @Before : Log avant chaque appel service =====
    @Before("execution(* tn.esprit.user_service.services.*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        log.info("📥 [AOP - BEFORE] Appel de la méthode : {} | Args : {}",
                joinPoint.getSignature().getName(),
                joinPoint.getArgs());
    }

    // ===== @After : Log après chaque appel service =====
    @After("execution(* tn.esprit.user_service.services.*.*(..))")
    public void logMethodExit(JoinPoint joinPoint) {
        log.info("📤 [AOP - AFTER] Fin de la méthode : {}",
                joinPoint.getSignature().getName());
    }

    // ===== @Around : Mesure de performance =====
    @Around("execution(* tn.esprit.user_service.services.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long duration = System.currentTimeMillis() - start;
        log.info("⚡ [AOP - AROUND] Méthode : {} | Temps d'exécution : {} ms",
                joinPoint.getSignature().getName(),
                duration);

        return result;
    }
}