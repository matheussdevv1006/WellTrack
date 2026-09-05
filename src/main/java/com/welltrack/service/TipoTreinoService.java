package com.welltrack.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.welltrack.model.TipoTreino;
import com.welltrack.repository.TipoTreinoRepository;

@Service
public class TipoTreinoService {

    @Autowired
    private TipoTreinoRepository repository;

    @Transactional
    public TipoTreino cadastrarTipoTreino(TipoTreino tipoTreino) {
        return repository.save(tipoTreino);
    }

    public TipoTreino buscarPorId(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tipo de treino não encontrado."));
    }

    public List<TipoTreino> listarTodos() {
        return repository.findAll();
    }

    public Page<TipoTreino> buscarPorNomeECalorias(
            String nome,
            BigDecimal caloriasPorHora,
            Pageable pageable) {

        return repository.findByNomeAndCaloriasPorHora(
            nome,
            caloriasPorHora,
            pageable
        );
    }

    @Transactional
    public TipoTreino atualizarTipoTreino(Long id, TipoTreino dados) {

        TipoTreino tipoTreino = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tipo de treino não encontrado."));

        tipoTreino.setNome(dados.getNome());
        tipoTreino.setCaloriasPorHora(dados.getCaloriasPorHora());

        return repository.save(tipoTreino);
    }

    @Transactional
    public void excluirTipoTreino(Long id) {

        TipoTreino tipoTreino = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tipo de treino não encontrado."));

        repository.delete(tipoTreino);
    }
}