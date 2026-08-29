package com.welltrack.model; // Ajuste o pacote conforme sua estrutura

import java.time.LocalDate;
import java.time.LocalTime;

import com.welltrack.Enum.QualidadeSono;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Sono") // Boa prática: usar prefixo ou caixa baixa no nome da tabela
public class Sono {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private QualidadeSono qualidadeSono;
    
    @Column(nullable = true)
    private LocalTime horarioDormiu;
    
    @Column(nullable = true)
    private LocalTime horarioAcordou; // Corrigido a grafia (era horarioAcodou)
    
    @Column(nullable = true)
    private LocalDate data;

    @Size(
        min = 1,
        max = 1000,
        message = "A descrição deve ter entre 1 e 1000 caracteres"
    )
    @Column(nullable = true)
    private String descricao;
    //descricao, data, horaacodou, horadormiu, qualidadesono, usuario
}