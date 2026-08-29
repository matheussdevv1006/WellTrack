package com.welltrack.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "Treino")
public class Treino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;//chave primaria
    
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;//chave segundaria

    @ManyToOne
    @JoinColumn(name = "tipo_treino_id", nullable = false)
    private TipoTreino tipoTreino;

    @NotNull(message = "A duração do treino é obrigatória")
    @Positive(message = "A duração deve ser maior que zero")
    @Column(nullable = false)
    private BigDecimal duracao;

    @NotNull(message = "A data e horário do treino são obrigatórios")
    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false)
    @Positive(message = "as calorias tem que ser positivas")
    private BigDecimal caloriasGastas;

    @Column(length = 500)
    private String observacao;
 
    //usuario tipotreino duracao dathora caloriagastas
}