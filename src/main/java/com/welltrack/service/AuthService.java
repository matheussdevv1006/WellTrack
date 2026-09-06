package com.welltrack.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.welltrack.Enum.Status;
import com.welltrack.dto.auth.LoginRequestDTO;
import com.welltrack.dto.auth.LoginResponseDTO;
import com.welltrack.model.Usuario;
import com.welltrack.repository.UsuarioRepository;

@Service
public class AuthService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    // Injeção por construtor: ideal para testes unitários com Mockito
    public AuthService(UsuarioRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Transactional(readOnly = true)
    public LoginResponseDTO logar(LoginRequestDTO loginDados) {

        // 1. Busca o usuário por e-mail
        Usuario usuario = repository.findByEmail(loginDados.getEmail())
                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos."));

        // 2. Valida se a conta do usuário está ativa
        if (usuario.getStatus() == Status.INATIVO) {
            throw new RuntimeException("Conta inativa. Entre em contato com o suporte.");
        }

        // 3. Valida se a senha bate com a hash BCrypt salva no banco
        if (!encoder.matches(loginDados.getSenha(), usuario.getSenha())) {
            throw new RuntimeException("E-mail ou senha inválidos.");
        }

        // Futuramente aqui será chamado o serviço do JWT (ex: jwtTokenProvider.gerarToken(usuario))
        String token = "TOKEN_AQUI";

        return new LoginResponseDTO(token);
    }
}