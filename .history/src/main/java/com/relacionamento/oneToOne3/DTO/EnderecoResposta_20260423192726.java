package com.relacionamento.oneToOne3.DTO;

import com.relacionamento.oneToOne3.model.Funcionario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record EnderecoResposta(

    
    @NotBlank(message="Rua não pode ser nula!")
    String rua,

    @Positive
    int numero,

    Funcionario funcionario
    
) {
    
}
