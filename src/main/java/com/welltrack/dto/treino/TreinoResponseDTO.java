package com.welltrack.dto.treino;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TreinoResponseDTO {
    private Long id;
    private Long tipoTreinoId;
    private String tipoTreinoNome;
    private BigDecimal duracao;
    private LocalDateTime dataHora;
    private BigDecimal caloriasGastas;
    private String observacao;
}