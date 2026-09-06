package com.welltrack.dto.usuario;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioRequestDTO {
	 	@NotBlank(message = "O nome é obrigatório")
	    private String nome;

	    @NotBlank(message = "O e-mail é obrigatório")
	    @Email(message = "Informe um e-mail válido")
	    private String email;

	    @NotNull(message = "A idade é obrigatória")
	    @Min(value = 1, message = "A idade deve ser maior que zero")
	    private Integer idade;

	    @NotNull(message = "O peso é obrigatório")
	    @Positive(message = "O peso deve ser maior que zero")
	    private BigDecimal peso;
	    
	    @NotNull(message = "O altura é obrigatório")
	    @Positive(message = "O altura deve ser maior que zero")
	    private BigDecimal altura;

	    @NotBlank(message = "A senha é obrigatória")
	    @Size(min = 6, message = "A senha deve possuir pelo menos 6 caracteres")
	    private String senha;
}
