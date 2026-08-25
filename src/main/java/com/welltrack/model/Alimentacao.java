package com.welltrack.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.welltrack.Enum.TipoRefeicao; // Ajuste se alterar o nome do pacote para minúsculo

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_alimentacao") // Recomendado usar tb_ no nome das tabelas
public class Alimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @NotNull(message = "O tipo de refeição é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoRefeicao tipoRefeicao;

    @NotNull(message = "A data da sua refeição é obrigatória")
    @Column(nullable = false)
    private LocalDateTime dataAlimentacao;

    @Size(min = 0, max = 1000)
    @Column(nullable = true)
    private String observacao;

    // Relacionamento 1:N com ItemAlimentacao
    @OneToMany(mappedBy = "alimentacao", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemAlimentacao> itens = new ArrayList<>();
}