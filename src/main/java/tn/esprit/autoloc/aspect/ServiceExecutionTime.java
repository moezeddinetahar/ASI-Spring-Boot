package tn.esprit.autoloc.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Mesure le temps d'exécution des méthodes publiques de la couche des services.
 */
@Aspect
@Component
@Slf4j
public class ServiceExecutionTime {

    @Around("execution(public * tn.esprit.autoloc.service..*(..))")
    public Object mesurer(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            // finally : le temps est aussi journalisé quand la méthode lève une exception
            long dureeMs = (System.nanoTime() - debut) / 1_000_000;
            log.info("{}.{} exécutée en {} ms",
                    joinPoint.getTarget().getClass().getSimpleName(),
                    joinPoint.getSignature().getName(), dureeMs);
        }
    }
}
