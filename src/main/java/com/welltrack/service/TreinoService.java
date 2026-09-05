package com.welltrack.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.welltrack.dto.treino.TreinoRequestDTO;
import com.welltrack.dto.treino.TreinoResponseDTO;
import com.welltrack.model.TipoTreino;
import com.welltrack.model.Treino;
import com.welltrack.model.Usuario;
import com.welltrack.repository.TipoTreinoRepository;
import com.welltrack.repository.TreinoRepository;
import com.welltrack.repository.UsuarioRepository;

@Service
public class TreinoService {

    @Autowired
    private TreinoRepository treinoRepository;

    @Autowired
    private TipoTreinoRepository tipoTreinoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;


    // CADASTRAR TREINO
    @Transactional
    public TreinoResponseDTO cadastrarTreino(
            Long usuarioId,
            TreinoRequestDTO dados) {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado.")
                );

        TipoTreino tipoTreino = tipoTreinoRepository.findById(dados.getTipoTreinoId())
                .orElseThrow(() ->
                        new RuntimeException("Tipo de treino não encontrado.")
                );

        BigDecimal duracaoHoras = dados.getDuracao()
                .divide(BigDecimal.valueOf(60));

        BigDecimal caloriasGastas = tipoTreino.getCaloriasPorHora()
                .multiply(duracaoHoras);

        Treino treino = new Treino();

        treino.setUsuario(usuario);
        treino.setTipoTreino(tipoTreino);
        treino.setDuracao(dados.getDuracao());
        treino.setDataHora(dados.getDataHora());
        treino.setCaloriasGastas(caloriasGastas);
        treino.setObservacao(dados.getObservacao());

        Treino treinoSalvo = treinoRepository.save(treino);

        return converterParaResponse(treinoSalvo);
    }


    // BUSCAR TREINO POR ID
    public TreinoResponseDTO buscarPorId(Long id) {

        Treino treino = treinoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Treino não encontrado.")
                );

        return converterParaResponse(treino);
    }


    // LISTAR TODOS OS TREINOS
    public List<TreinoResponseDTO> listarTodos() {

        return treinoRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .toList();
    }


    // ATUALIZAR TREINO
    @Transactional
    public TreinoResponseDTO atualizarTreino(
            Long id,
            TreinoRequestDTO dados) {

        Treino treino = treinoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Treino não encontrado.")
                );

        TipoTreino tipoTreino = tipoTreinoRepository.findById(
                dados.getTipoTreinoId()
        ).orElseThrow(() ->
                new RuntimeException("Tipo de treino não encontrado.")
        );

        BigDecimal duracaoHoras = dados.getDuracao()
                .divide(BigDecimal.valueOf(60));

        BigDecimal caloriasGastas = tipoTreino.getCaloriasPorHora()
                .multiply(duracaoHoras);

        treino.setTipoTreino(tipoTreino);
        treino.setDuracao(dados.getDuracao());
        treino.setDataHora(dados.getDataHora());
        treino.setCaloriasGastas(caloriasGastas);
        treino.setObservacao(dados.getObservacao());

        Treino treinoAtualizado = treinoRepository.save(treino);

        return converterParaResponse(treinoAtualizado);
    }


    // EXCLUIR TREINO
    @Transactional
    public void excluirTreino(Long id) {

        Treino treino = treinoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Treino não encontrado.")
                );

        treinoRepository.delete(treino);
    }


    // CONVERTER ENTITY PARA RESPONSE DTO
    private TreinoResponseDTO converterParaResponse(Treino treino) {

        return new TreinoResponseDTO(
                treino.getId(),
                treino.getTipoTreino().getId(),
                treino.getTipoTreino().getNome(),
                treino.getDuracao(),
                treino.getDataHora(),
                treino.getCaloriasGastas(),
                treino.getObservacao()
        );
    }
}