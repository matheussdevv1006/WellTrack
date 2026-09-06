package com.welltrack.dto.alimentacao;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemAlimentacaoResponseDTO {

    private Long id;
    private Long alimentoId;
    private String nomeAlimento;
    private BigDecimal quantidadeGrams;
    private BigDecimal caloriasCalculadas;
}