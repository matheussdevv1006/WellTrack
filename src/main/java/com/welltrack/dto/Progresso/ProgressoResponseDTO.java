package com.welltrack.dto.Progresso;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgressoResponseDTO {

    private Long id;
    private Long usuarioId;
    private LocalDate dataRegistro;
    private BigDecimal peso;
    private Integer frequenciaTreino;
    private Double horasSono;
    private String observacoes;
}