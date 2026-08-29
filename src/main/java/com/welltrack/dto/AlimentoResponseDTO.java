package com.welltrack.dto;

import java.math.BigDecimal;

public record AlimentoResponseDTO(
    Long id,
    String nome,
    String categoria,
    BigDecimal calorias100g,
    BigDecimal proteinas100g,
    BigDecimal carboidratos100g,
    BigDecimal gorduras100g,
    BigDecimal fibras100g
) {}