package com.welltrack.dto.sono;

import java.time.LocalDate;
import java.time.LocalTime;

import com.welltrack.Enum.QualidadeSono;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SonoRequestDTO {

    @NotNull(message = "A qualidade do sono é obrigatória")
    private QualidadeSono qualidadeSono;

    private LocalTime horarioDormiu;

    private LocalTime horarioAcordou;

    @NotNull(message = "A data é obrigatória")
    private LocalDate data;

    private String descricao;
}