package com.welltrack.dto.usuario;

import java.math.BigDecimal;

import com.welltrack.Enum.Acesso;
import com.welltrack.Enum.Status;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponseDTO {
	 	private Long id;
	    private String nome;
	    private String email;
	    private Integer idade;
	    private BigDecimal peso;
	    private BigDecimal altura;
	    private Acesso acesso;
	    private Status status;
}
