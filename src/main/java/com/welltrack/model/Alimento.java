package com.welltrack.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.welltrack.Enum.Categoria;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Alimento")
public class Alimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do alimento é obrigatório")
    @Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotNull(message = "A categoria é obrigatória")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Categoria categoria; // "Proteínas", "Grãos", "Frutas"

    @NotNull(message = "As calorias são obrigatórias")
    @PositiveOrZero(message = "As calorias não podem ser negativas")
    @Column(nullable = false)
    private BigDecimal calorias100g;

    @NotNull(message = "A quantidade de proteínas é obrigatória")
    @PositiveOrZero(message = "A proteína não pode ser negativa")
    @Column(nullable = false)
    private BigDecimal proteinas100g;

    @NotNull(message = "A quantidade de carboidratos é obrigatória")
    @PositiveOrZero(message = "O carboidrato não pode ser negativo")
    @Column(nullable = false)
    private BigDecimal carboidratos100g;

    @NotNull(message = "A quantidade de gorduras é obrigatória")
    @PositiveOrZero(message = "A gordura não pode ser negativa")
    @Column(nullable = false)
    private BigDecimal gorduras100g;

    @PositiveOrZero(message = "As fibras não podem ser negativas")
    @Column(nullable = true)
    private BigDecimal fibras100g; // Campo opcional (nullable = true)
}