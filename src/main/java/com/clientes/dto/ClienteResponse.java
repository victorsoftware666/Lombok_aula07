package com.clientes.dto;
import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class ClienteResponse {
	
	 private Long id;
	    private String nome;
	    private String email;
	    private String telefone;
	    private String cidade;

}
