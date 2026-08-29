package com.welltrack.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "Progresso")
public class Progresso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @NotNull(message = "A data do registro de progresso é obrigatória")
    @Column(nullable = false)
    private LocalDate dataRegistro; 

    @PositiveOrZero(message = "O peso não pode ser negativo")
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal peso; 

    @PositiveOrZero(message = "A frequência de treinos não pode ser negativa")
    @Column(nullable = false)
    private Integer frequenciaTreino; 

    @PositiveOrZero(message = "As horas de sono não podem ser negativas")
    @Column(nullable = false)
    @PositiveOrZero
    private Double horasSono; 

    @Column(length = 500)
    private String observacoes; 
    
    //
}