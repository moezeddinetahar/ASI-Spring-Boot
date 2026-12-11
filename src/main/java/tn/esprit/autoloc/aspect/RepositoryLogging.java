package tn.esprit.autoloc.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Component;

/**
 * Journalise le début et la fin de chaque méthode publique de la couche des dépôts.
 * Même Logger (SLF4J via @Slf4j) que AgenceLoggerReporter.
 */
@Aspect
@Component
@Slf4j
public class RepositoryLogging {

    // toutes les méthodes publiques des dépôts Spring Data, y compris celles héritées (findById, save...)
    @Pointcut("execution(public * org.springframework.data.repository.Repository+.*(..))")
    public void depots() {
        // signature du point de coupe, sans corps
    }

    @Before("depots()")
    public void debut(JoinPoint joinPoint) {
        log.info("Début de {}.{}", nomDepot(joinPoint), joinPoint.getSignature().getName());
    }

    @After("depots()")
    public void fin(JoinPoint joinPoint) {
        log.info("Fin de {}.{}", nomDepot(joinPoint), joinPoint.getSignature().getName());
    }

    // le proxy implémente notre interface (IAgenceRepository...) : plus parlant que CrudRepository
    static String nomDepot(JoinPoint joinPoint) {
        Object proxy = joinPoint.getThis();
        if (proxy != null) {
            for (Class<?> interfaceDepot : proxy.getClass().getInterfaces()) {
                if (Repository.class.isAssignableFrom(interfaceDepot)) {
                    return interfaceDepot.getSimpleName();
                }
            }
        }
        return joinPoint.getSignature().getDeclaringType().getSimpleName();
    }
}
