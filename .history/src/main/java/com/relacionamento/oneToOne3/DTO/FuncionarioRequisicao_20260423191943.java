package com.relacionamento.oneToOne3.DTO;

import com.relacionamento.oneToOne3.model.Endereco;

import jakarta.validation.constraints.NotBlank;

public record FuncionarioRequisicao(

    @NotBlank(message="")
    String nome,

    Endereco endereco

) {}
