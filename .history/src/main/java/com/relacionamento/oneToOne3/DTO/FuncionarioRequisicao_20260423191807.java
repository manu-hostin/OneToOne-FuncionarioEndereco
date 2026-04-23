package com.relacionamento.oneToOne3.DTO;

import com.relacionamento.oneToOne3.model.Endereco;

public record FuncionarioRequisicao(

    int id,

    String nome,

    Endereco endereco

) {}
