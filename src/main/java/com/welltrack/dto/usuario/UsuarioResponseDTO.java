package com.welltrack.dto.usuario;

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
	    private Double peso;
	    private Acesso acesso;
	    private Status status;
}
