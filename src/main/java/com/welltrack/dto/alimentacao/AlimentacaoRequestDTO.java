package com.welltrack.dto.alimentacao;

import java.time.LocalDateTime;
import java.util.List;

import com.welltrack.Enum.TipoRefeicao;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlimentacaoRequestDTO {

    @NotNull(message = "O tipo de refeição é obrigatório")
    private TipoRefeicao tipoRefeicao;

    @NotNull(message = "A data e hora da refeição são obrigatórias")
    private LocalDateTime dataAlimentacao;

    private String observacao;

    @NotEmpty(message = "A refeição deve ter pelo menos um alimento")
    private List<ItemAlimentacaoRequestDTO> itens;
}