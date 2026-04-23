package com.relacionamento.oneToOne3.mapper;

import javax.crypto.Mac;

import org.springframework.stereotype.Component;

import com.relacionamento.oneToOne3.DTO.FuncionarioRequisicao;
import com.relacionamento.oneToOne3.DTO.FuncionarioResposta;
import com.relacionamento.oneToOne3.model.Funcionario;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Component
@AllArgsConstructor
public class FuncionarioMapper {
    
    public Funcionario paraEntidade (FuncionarioRequisicao requisicao) {
        return new Funcionario (
            requisicao.nome(),
            requisicao.endereco()
        );
    }

    public FuncionarioResposta paraResposta (Funcionario funcionario) {
        return new FuncionarioResposta(
            funcionario.getId(),
            funcionario.getNome(),
            funcionario.getEndereco(),
            funcionario.get
        );
    }
}
