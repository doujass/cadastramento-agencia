package com.agencias.controller;

import com.agencias.dto.UsuarioRequest;
import com.agencias.model.Usuario;
import com.agencias.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Operation(
            summary = "Cadastrar usuário",
            description = "Cria um novo usuário com login, senha e role (ROLE_USER ou ROLE_ADMIN)"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuário cadastrado com sucesso",
                    content = @Content(
                            schema = @Schema(implementation = Usuario.class),
                            examples = @ExampleObject(
                                    name = "Exemplo de resposta",
                                    value = "{\n" +
                                            "  \"id\": 1,\n" +
                                            "  \"username\": \"douglas\",\n" +
                                            "  \"password\": \"$2a$10$abc...\",\n" +
                                            "  \"role\": \"ROLE_USER\"\n" +
                                            "}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Requisição inválida",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(value = "{ \"error\": \"posX e posY são obrigatórios\" }")
                    )
            )
    })
    @PostMapping("/cadastrar")
    public ResponseEntity<Usuario> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados do usuário para cadastro",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = UsuarioRequest.class),
                            examples = @ExampleObject(
                                    name = "Exemplo de requisição",
                                    value = "{\n" +
                                            "  \"username\": \"douglas\",\n" +
                                            "  \"password\": \"123456\",\n" +
                                            "  \"role\": \"ROLE_USER\"\n" +
                                            "}"
                            )
                    )
            )
            @RequestBody UsuarioRequest request
    ) {
        Usuario usuario = usuarioService.cadastrar(request);
        return ResponseEntity.ok(usuario);
    }
}
