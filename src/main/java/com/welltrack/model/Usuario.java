package com.welltrack.model;



import java.math.BigDecimal;

import com.welltrack.Enum.Acesso;
import com.welltrack.Enum.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "Usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(
        min = 3,
        max = 100,
        message = "O nome deve ter no mínimo 3 e no máximo 100 caracteres"
    )
    @NotBlank(message = "O nome é obrigatório")
    @Column(length = 100, nullable = false)
    private String nome;

    @Size(
        min = 10,
        max = 100,
        message = "O e-mail deve ter no mínimo 10 e no máximo 100 caracteres"
    )
    @Email(message = "Informe um e-mail válido")
    @NotBlank(message = "O e-mail é obrigatório")
    @Column(nullable = false, length = 100, unique = true)
    private String email;

    @NotNull(message = "A idade é obrigatória")
    @Min(value = 13, message = "A idade mínima é 13 anos")
    @Max(value = 120, message = "Informe uma idade válida")
    @Column(nullable = false)
    private Integer idade;

    @NotNull(message = "O peso é obrigatório")
    @Positive(message = "O peso deve ser maior que zero")
    @Column(nullable = false)
    private BigDecimal peso;
    
    @NotNull(message = "O altura é obrigatório")
    @Positive(message = "O altura deve ser maior que zero")
    @Column(nullable = false)
    private BigDecimal altura;

    @NotBlank(message = "A senha é obrigatória")
    @Size(
        min = 6,
        max = 256,
        message = "A senha deve ter entre 6 e 256 caracteres"
    )
    @Column(nullable = false, length = 256)
    private String senha;

    @NotNull(message = "O tipo de acesso é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Acesso acesso;

    @NotNull(message = "O status é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(length = 500)
    private String token;
    
    //status, acesso senha altura peso idade email nome
}
