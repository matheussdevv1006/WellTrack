package com.welltrack.dto.alimento;

import java.math.BigDecimal;

import com.welltrack.Enum.Categoria;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlimentoRequestDTO {

    @NotBlank(message = "O nome do alimento é obrigatório")
    private String nome;

    @NotNull(message = "A categoria é obrigatória")
    private Categoria categoria;

    @NotNull(message = "A quantidade de calorias é obrigatória")
    @PositiveOrZero(message = "As calorias não podem ser negativas")
    private BigDecimal calorias100g;

    @NotNull(message = "A quantidade de proteínas é obrigatória")
    @PositiveOrZero(message = "A proteína não pode ser negativa")
    private BigDecimal proteinas100g;

    @NotNull(message = "A quantidade de carboidratos é obrigatória")
    @PositiveOrZero(message = "O carboidrato não pode ser negativo")
    private BigDecimal carboidratos100g;

    @NotNull(message = "A quantidade de gorduras é obrigatória")
    @PositiveOrZero(message = "A gordura não pode ser negativa")
    private BigDecimal gorduras100g;

    @PositiveOrZero(message = "As fibras não podem ser negativas")
    private BigDecimal fibras100g;
}