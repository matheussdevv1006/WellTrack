package com.welltrack.dto.sono;

import java.time.LocalDate;
import java.time.LocalTime;

import com.welltrack.Enum.QualidadeSono;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SonoResponseDTO {

    private Long id;
    private Long usuarioId;
    private QualidadeSono qualidadeSono;
    private LocalTime horarioDormiu;
    private LocalTime horarioAcordou;
    private LocalDate data;
    private String descricao;
}