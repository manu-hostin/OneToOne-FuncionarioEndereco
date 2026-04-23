package com.relacionamento.oneToOne3.DTO;

import jakarta.validation.constraints.NotBlank;

public record FuncionarioRequisicao(

    @NotBlank(message="Funcionário não pode ser nulo!")
    String nome,

    EnderecoRequisicao endereco

) {}
