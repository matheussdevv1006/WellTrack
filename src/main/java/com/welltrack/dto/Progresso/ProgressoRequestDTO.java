package com.welltrack.dto.Progresso;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgressoRequestDTO {

    @NotNull(message = "A data do registro é obrigatória")
    private LocalDate dataRegistro;

    @NotNull(message = "O peso é obrigatório")
    @PositiveOrZero(message = "O peso não pode ser negativo")
    private BigDecimal peso;

    @NotNull(message = "A frequência de treinos é obrigatória")
    @PositiveOrZero(message = "A frequência não pode ser negativa")
    private Integer frequenciaTreino;

    @NotNull(message = "As horas de sono são obrigatórias")
    @PositiveOrZero(message = "As horas de sono não podem ser negativas")
    private Double horasSono;

    private String observacoes;
}