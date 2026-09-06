package com.welltrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.welltrack.model.Alimentacao;
import com.welltrack.model.ItemAlimentacao;

public interface itemAlimentacaoRepository extends JpaRepository<ItemAlimentacao, Long> {
	// 1. Buscar todos os itens associados a uma refeição específica
    // Fundamental na Service para carregar os alimentos do prato e aplicar a regra de três
    List<ItemAlimentacao> findByAlimentacao(Alimentacao alimentacao);

    // 2. Buscar itens associados a uma refeição pelo ID da Alimentacao
    List<ItemAlimentacao> findByAlimentacaoId(Long alimentacaoId);

    // 3. Buscar em quais registros um alimento do catálogo foi utilizado
    // Útil para impedir a exclusão do alimento no catálogo se ele já estiver associado a algum histórico
    List<ItemAlimentacao> findByAlimento(AlimentoRepository alimento);

}
