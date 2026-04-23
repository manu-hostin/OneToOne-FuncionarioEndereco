package com.relacionamento.oneToOne3.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record EnderecoRequisicao(

    @NotBlank(message="Rua não pode ser nula!")
    String rua,

    @Positive
    int numero

) {}
