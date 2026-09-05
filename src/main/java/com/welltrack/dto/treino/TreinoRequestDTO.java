package com.welltrack.dto.treino;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TreinoRequestDTO {
    @NotNull(message = "O tipo de treino é obrigatório")
    private Long tipoTreinoId;

    @NotNull(message = "A duração é obrigatória")
    @Positive(message = "A duração deve ser maior que zero")
    private BigDecimal duracao;

    @NotNull(message = "A data e hora são obrigatórias")
    private LocalDateTime dataHora;

    private String observacao;
}