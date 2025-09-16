package com.agencias.controller;

import com.agencias.dto.AgenciaRequest;
import com.agencias.model.Agencia;
import com.agencias.service.AgenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/desafio")
@SecurityRequirement(name = "bearerAuth")
public class AgenciaController {

    private static final Logger log = LoggerFactory.getLogger(AgenciaController.class);
    private final AgenciaService service;

    public AgenciaController(AgenciaService service) {
        this.service = service;
    }

    @Operation(summary = "Cadastrar uma agência", description = "Cadastra uma nova agência em coordenadas X e Y")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Agência cadastrada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida")
    })
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody AgenciaRequest req) {
        log.info("Recebida requisição para cadastrar agência: {}", req);

        if (req.getPosX() == null || req.getPosY() == null) {
            log.error("Falha ao cadastrar: posX ou posY nulos. Payload recebido: {}", req);
            return ResponseEntity.badRequest().body("posX e posY são obrigatórios");
        }

        Agencia saved = service.save(req.getPosX(), req.getPosY());
        log.info("Agência cadastrada com sucesso: {}", saved);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Consultar distâncias", description = "Retorna as distâncias entre o usuário e as agências cadastradas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso")
    })
    @GetMapping("/distancia")
    public ResponseEntity<Map<String, String>> distancia(@RequestParam double posX, @RequestParam double posY) {
        log.info("Requisição recebida para calcular distâncias do usuário em posX={}, posY={}", posX, posY);
        Map<String, String> resultado = service.calcularDistanciasOrdenadas(posX, posY);
        log.info("Consulta de distâncias concluída. Resultado: {}", resultado);
        return ResponseEntity.ok(resultado);
    }
}
