package com.welltrack.dto.alimentacao;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResumoNutricionalDTO {

    private LocalDate data;
    private BigDecimal totalCalorias;
    private BigDecimal totalProteinas;
    private BigDecimal totalCarboidratos;
    private BigDecimal totalGorduras;
    private BigDecimal totalFibras;
}