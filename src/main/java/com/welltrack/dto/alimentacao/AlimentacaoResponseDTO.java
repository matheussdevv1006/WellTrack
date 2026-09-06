package com.welltrack.dto.alimentacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.welltrack.Enum.TipoRefeicao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlimentacaoResponseDTO {

    private Long id;
    private Long usuarioId;
    private TipoRefeicao tipoRefeicao;
    private LocalDateTime dataAlimentacao;
    private String observacao;
    private List<ItemAlimentacaoResponseDTO> itens;
    private BigDecimal totalCalorias;
}