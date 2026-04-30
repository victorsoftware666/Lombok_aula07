package com.clientes.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class ClienteRequest {
	 @NotBlank
	    private String nome;

	    @Email
	    private String email;

	    @NotBlank
	    private String telefone;

	    @NotBlank
	    private String cidade;

}
