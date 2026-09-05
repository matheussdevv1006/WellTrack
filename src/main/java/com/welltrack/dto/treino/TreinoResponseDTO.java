package com.welltrack.dto.treino;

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
    private Integer duracaoMinutos;
    private LocalDateTime dataHora;
    private Double caloriasGastas;
    private String observacao;
}
