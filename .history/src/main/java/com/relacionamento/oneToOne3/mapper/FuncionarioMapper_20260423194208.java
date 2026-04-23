package com.relacionamento.oneToOne3.mapper;

import org.springframework.stereotype.Component;

import com.relacionamento.oneToOne3.DTO.FuncionarioRequisicao;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FuncionarioMapper {
    
    public Funcionario paraEntidade (FuncionarioRequisicao requisicao) {
        return new Funcionario (
            requisicao.nome(),
            requisicao.endereco()
        )
    }
}
