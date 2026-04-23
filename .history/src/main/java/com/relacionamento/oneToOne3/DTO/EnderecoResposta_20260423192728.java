package com.relacionamento.oneToOne3.DTO;

import com.relacionamento.oneToOne3.model.Funcionario;

public record EnderecoResposta(

    
    String rua,

    int numero,

    Funcionario funcionario

) {
    
}
