package com.welltrack.dto.usuario;

import java.math.BigDecimal;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioUpdateRequestDTO {

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "E-mail inválido")
    private String email;

    // Senha Opcional (sem @NotBlank)
    private String senha;

    @NotNull(message = "A idade é obrigatória")
    @Min(value = 1, message = "Idade inválida")
    private Integer idade;

    @NotNull(message = "O peso é obrigatório")
    @Positive(message = "O peso deve ser um valor positivo")
    private BigDecimal peso;

    @NotNull(message = "A altura é obrigatória")
    @Positive(message = "A altura deve ser uma valor positivo")
    private BigDecimal altura;

  
}