package com.welltrack.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.welltrack.dto.auth.LoginRequestDTO;
import com.welltrack.dto.auth.LoginResponseDTO;
import com.welltrack.model.Usuario;
import com.welltrack.repository.UsuarioRepository;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository repository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public LoginResponseDTO logar(LoginRequestDTO loginDados) {

        Usuario usuario = repository.findByEmail(loginDados.getEmail())
                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos."));

        if (!encoder.matches(loginDados.getSenha(), usuario.getSenha())) {
            throw new RuntimeException("E-mail ou senha inválidos.");
        }

        // Aqui futuramente vamos gerar o JWT
        String token = "TOKEN_AQUI";

        return new LoginResponseDTO(token);
    }
}