package com.relacionamento.oneToOne3.DTO;

import com.relacionamento.oneToOne3.model.Endereco;

public record FuncionarioRequisicao(


    String nome,

    Endereco endereco

) {}
