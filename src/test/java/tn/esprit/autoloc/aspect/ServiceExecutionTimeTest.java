package tn.esprit.autoloc.aspect;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.aop.aspectj.annotation.AspectJProxyFactory;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.service.ContratServiceImpl;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(OutputCaptureExtension.class)
class ServiceExecutionTimeTest {

    private IContratRepository repository;
    private IContratService service;

    @BeforeEach
    void setUp() {
        repository = mock(IContratRepository.class);
        AspectJProxyFactory factory = new AspectJProxyFactory(new ContratServiceImpl(repository));
        factory.addAspect(new ServiceExecutionTime());
        service = factory.getProxy();
    }

    @Test
    void journaliseLeTempsDExecutionDUnService(CapturedOutput sortie) {
        when(repository.findAll()).thenReturn(List.of());

        assertThat(service.findAll()).isEmpty();
        assertThat(sortie.getOut()).containsPattern("ContratServiceImpl\\.findAll exécutée en \\d+ ms");
    }

    @Test
    void journaliseLeTempsMemeEnCasDException(CapturedOutput sortie) {
        when(repository.findById(9L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(9L)).isInstanceOf(ResourceNotFoundException.class);
        assertThat(sortie.getOut()).containsPattern("ContratServiceImpl\\.findById exécutée en \\d+ ms");
    }
}
