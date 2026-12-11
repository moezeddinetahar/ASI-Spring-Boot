package tn.esprit.autoloc.aspect;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.aop.aspectj.annotation.AspectJProxyFactory;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(OutputCaptureExtension.class)
class RepositoryLoggingTest {

    private IAgenceRepository cible;
    private IAgenceRepository depot;

    @BeforeEach
    void setUp() {
        // même mécanisme que Spring : un proxy qui applique l'aspect autour du dépôt
        cible = mock(IAgenceRepository.class);
        AspectJProxyFactory factory = new AspectJProxyFactory(cible);
        factory.addAspect(new RepositoryLogging());
        depot = factory.getProxy();
    }

    @Test
    void journaliseLeDebutEtLaFinDUneMethodeDuDepot(CapturedOutput sortie) {
        when(cible.findByNom("Lac")).thenReturn(List.of());

        depot.findByNom("Lac");

        assertThat(sortie.getOut())
                .contains("Début de IAgenceRepository.findByNom")
                .contains("Fin de IAgenceRepository.findByNom");
        assertThat(sortie.getOut().indexOf("Début de IAgenceRepository.findByNom"))
                .isLessThan(sortie.getOut().indexOf("Fin de IAgenceRepository.findByNom"));
    }

    @Test
    void journaliseAussiLesMethodesHeritees(CapturedOutput sortie) {
        depot.findAll();

        assertThat(sortie.getOut())
                .contains("Début de IAgenceRepository.findAll")
                .contains("Fin de IAgenceRepository.findAll");
    }

    @Test
    void journaliseLaFinMemeEnCasDException(CapturedOutput sortie) {
        when(cible.findByNom("Erreur")).thenThrow(new IllegalStateException("base indisponible"));

        assertThatThrownBy(() -> depot.findByNom("Erreur")).isInstanceOf(IllegalStateException.class);
        assertThat(sortie.getOut()).contains("Fin de IAgenceRepository.findByNom");
    }
}
