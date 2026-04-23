package com.relacionamento.oneToOne3.DTO;

import com.relacionamento.oneToOne3.model.Endereco;

import jakarta.validation.constraints.NotBlank;

public record EnderecoRequisicao(

     @NotBlank(message="Funcionário não pode ser nulo!")
    String nome,

    Endereco endereco
    
) {
    
}
