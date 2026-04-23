package com.relacionamento.oneToOne3.DTO;

import com.relacionamento.oneToOne3.model.Funcionario;

import jakarta.validation.constraints.Positive;

public record EnderecoResposta(

    
    String rua,

    @Positive
    int numero,

    Funcionario funcionario

) {
    
}
