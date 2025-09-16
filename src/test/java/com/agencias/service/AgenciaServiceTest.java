package com.agencias.service;

import com.agencias.model.Agencia;
import com.agencias.repository.AgenciaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
class AgenciaServiceTest {

    private AgenciaRepository repo;
    private AgenciaService service;

    @BeforeEach
    void setUp() {
        repo = Mockito.mock(AgenciaRepository.class);
        service = new AgenciaService(repo);
    }

    @Test
    void deveSalvarAgencia() {
        Agencia agencia = new Agencia(10, -5);
        when(repo.save(any(Agencia.class))).thenReturn(agencia);

        Agencia salvo = service.save(10, -5);

        assertThat(salvo.getPosX()).isEqualTo(10);
        assertThat(salvo.getPosY()).isEqualTo(-5);
        verify(repo, times(1)).save(any(Agencia.class));
    }

    @Test
    void deveCalcularDistanciasOrdenadas() {
        Agencia a1 = new Agencia(0, 0);
        Agencia a2 = new Agencia(3, 4);
        Agencia a3 = new Agencia(10, 0);

        try {
            var f = Agencia.class.getDeclaredField("id");
            f.setAccessible(true);
            f.set(a1, 1L);
            f.set(a2, 2L);
            f.set(a3, 3L);
        } catch (Exception ignored) {}

        when(repo.findAll()).thenReturn(List.of(a1, a2, a3));

        Map<String, String> resultado = service.calcularDistanciasOrdenadas(0, 0);

        assertThat(resultado.keySet()).containsExactly("AGENCIA_1", "AGENCIA_2", "AGENCIA_3");
        assertThat(resultado.get("AGENCIA_1")).contains("0");
        assertThat(resultado.get("AGENCIA_2")).contains("5");
        assertThat(resultado.get("AGENCIA_3")).contains("10");
    }
}
