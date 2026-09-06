package com.welltrack.dto.alimento;

import java.math.BigDecimal;

import com.welltrack.Enum.Categoria;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlimentoResponseDTO {

    private Long id;
    private String nome;
    private Categoria categoria;
    private BigDecimal calorias100g;
    private BigDecimal proteinas100g;
    private BigDecimal carboidratos100g;
    private BigDecimal gorduras100g;
    private BigDecimal fibras100g;
}