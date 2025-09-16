package com.agencias.controller;

import com.agencias.model.Agencia;
import com.agencias.service.AgenciaService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = AgenciaController.class)
class AgenciaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AgenciaService service;

    @Test
    void deveCadastrarAgenciaComSucesso() throws Exception {
        Agencia agencia = new Agencia(10, -5);
        Mockito.when(service.save(10.0, -5.0)).thenReturn(agencia);

        mockMvc.perform(post("/desafio/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"posX\":10, \"posY\":-5}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.posX").value(10))
                .andExpect(jsonPath("$.posY").value(-5));
    }

    @Test
    void deveRetornarErroQuandoBodyInvalido() throws Exception {
        mockMvc.perform(post("/desafio/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"posX\":null, \"posY\":-5}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveRetornarDistancias() throws Exception {
        Mockito.when(service.calcularDistanciasOrdenadas(anyDouble(), anyDouble()))
                .thenReturn(Map.of("AGENCIA_1", "distancia = 5.0"));

        mockMvc.perform(get("/desafio/distancia")
                        .param("posX", "0")
                        .param("posY", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.AGENCIA_1").value("distancia = 5.0"));
    }
}
