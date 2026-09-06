package com.welltrack.dto.meta;

import java.time.LocalDate;

import com.welltrack.Enum.StatusMeta;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetaResponseDTO {

    private Long id;
    private Long usuarioId;
    private String descricao;
    private String objetivo;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private StatusMeta status;
}