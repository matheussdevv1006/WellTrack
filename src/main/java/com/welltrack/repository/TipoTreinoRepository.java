package com.welltrack.repository;

import java.math.BigDecimal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.welltrack.model.TipoTreino;


public interface TipoTreinoRepository extends JpaRepository<TipoTreino, Long> {

    // 1. Busca exata pelo nome E pelas calorias por hora
    Page<TipoTreino> findByNomeAndCaloriasPorHora(String nome, BigDecimal caloriasPorHora, Pageable pageable);
    
    //2. bursca somete o nome do tipo de treino 

    
}