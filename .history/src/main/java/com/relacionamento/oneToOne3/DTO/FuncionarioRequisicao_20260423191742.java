package com.relacionamento.oneToOne3.DTO;

import com.relacionamento.oneToOne3.model.Endereco;

import jakarta.persistence.Column;
import jakarta.persistence.OneToOne;

public record FuncionarioRequisicao(

    private int id;

    @Column(nullable = false)
    private String nome;

    @OneToOne(mappedBy="funcionario")
    private Endereco endereco;

) {
    
}
