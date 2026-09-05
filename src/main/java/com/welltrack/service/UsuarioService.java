package com.welltrack.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.welltrack.Enum.Acesso;
import com.welltrack.Enum.Status;
import com.welltrack.dto.usuario.UsuarioRequestDTO;
import com.welltrack.dto.usuario.UsuarioResponseDTO;
import com.welltrack.model.Usuario;
import com.welltrack.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // CADASTRAR USUÁRIO
    @Transactional
    public UsuarioResponseDTO cadastrarUsuario(UsuarioRequestDTO dados) {

        if (repository.findByEmail(dados.getEmail()).isPresent()) {
            throw new RuntimeException("Já existe um usuário com esse e-mail.");
        }

        Usuario usuario = new Usuario();

        usuario.setNome(dados.getNome());
        usuario.setEmail(dados.getEmail());
        usuario.setIdade(dados.getIdade());
        usuario.setPeso(dados.getPeso());

        // Criptografa a senha antes de salvar
        usuario.setSenha(encoder.encode(dados.getSenha()));

        // Valores definidos pelo sistema
        usuario.setAcesso(Acesso.USUARIO);
        usuario.setStatus(Status.ATIVO);

        Usuario usuarioSalvo = repository.save(usuario);

        return new UsuarioResponseDTO(
                usuarioSalvo.getId(),
                usuarioSalvo.getNome(),
                usuarioSalvo.getEmail(),
                usuarioSalvo.getIdade(),
                usuarioSalvo.getPeso(),
                usuarioSalvo.getAcesso(),
                usuarioSalvo.getStatus()
        );   
        
    }
    
    
 // BUSCAR USUÁRIO POR ID
    public UsuarioResponseDTO buscarPorId(Long id) {

        Usuario usuario = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado.")
                );

        return converterParaResponse(usuario);
    }

    // BUSCAR USUÁRIO POR E-MAIL
    public UsuarioResponseDTO buscarPorEmail(String email) {

        Usuario usuario = repository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado.")
                );

        return converterParaResponse(usuario);
    }


    // LISTAR TODOS OS USUÁRIOS
    public List<UsuarioResponseDTO> listarTodos() {

        List<Usuario> usuarios = repository.findAll();

        return usuarios.stream()
                .map(this::converterParaResponse)
                .toList();
    }

    // ATUALIZAR USUÁRIO
    @Transactional
    public UsuarioResponseDTO atualizarUsuario(Long id, UsuarioRequestDTO dados) {

        Usuario usuario = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado.")
                );

        if (!usuario.getEmail().equals(dados.getEmail())
                && repository.findByEmail(dados.getEmail()).isPresent()) {

            throw new RuntimeException("Já existe um usuário com esse e-mail.");
        }

        usuario.setNome(dados.getNome());
        usuario.setEmail(dados.getEmail());
        usuario.setIdade(dados.getIdade());
        usuario.setPeso(dados.getPeso());

        if (dados.getSenha() != null && !dados.getSenha().isBlank()) {
            usuario.setSenha(encoder.encode(dados.getSenha()));
        }

        Usuario usuarioAtualizado = repository.save(usuario);

        return converterParaResponse(usuarioAtualizado);
    }

    // INATIVAR USUÁRIO
    @Transactional
    public UsuarioResponseDTO inativarUsuario(Long id) {

        Usuario usuario = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado.")
                );

        usuario.setStatus(Status.INATIVO);

        Usuario usuarioAtualizado = repository.save(usuario);

        return converterParaResponse(usuarioAtualizado);
    }

    // CONVERTER ENTITY PARA RESPONSE DTO
    private UsuarioResponseDTO converterParaResponse(Usuario usuario) {

        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getIdade(),
                usuario.getPeso(),
                usuario.getAcesso(),
                usuario.getStatus()
        );
    }
}