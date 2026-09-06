package com.welltrack.dto.alimentacao;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemAlimentacaoRequestDTO {

    @NotNull(message = "O ID do alimento é obrigatório")
    private Long alimentoId;

    @NotNull(message = "A quantidade em gramas é obrigatória")
    @Positive(message = "A quantidade deve ser maior que zero")
    private BigDecimal quantidade;
}