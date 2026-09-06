package com.welltrack.dto.TipoTreino;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TipoTreinoRequestDTO {

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotNull(message = "As calorias por hora são obrigatórias")
    @Positive(message = "As calorias por hora devem ser maiores que zero")
    private BigDecimal caloriasPorHora;
}