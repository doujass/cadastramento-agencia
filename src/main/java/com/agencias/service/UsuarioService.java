package com.agencias.service;

import com.agencias.dto.UsuarioRequest;
import com.agencias.model.Usuario;
import com.agencias.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario cadastrar(UsuarioRequest request) {
        Usuario usuario = new Usuario(
                request.getUsername(),
                passwordEncoder.encode(request.getPassword()), // senha encriptada
                request.getRole() != null ? request.getRole() : "ROLE_USER"
        );
        return usuarioRepository.save(usuario);
    }
}
