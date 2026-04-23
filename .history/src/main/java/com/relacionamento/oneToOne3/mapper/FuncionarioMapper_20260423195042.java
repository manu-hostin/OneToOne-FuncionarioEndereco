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

    private final EnderecoMapper enderecoMapper;
    
    public Funcionario paraEntidade (FuncionarioRequisicao requisicao) {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome(requisicao.nome());

        var endereco = enderecoMapper.paraEntidade(requisicao.endereco());

        endereco.setFuncionario(funcionario);
        funcionario.setEndereco(enderecoMapper.paraEntidade(requisicao.getEndereco));

        return funcionario;
    }

    public FuncionarioResposta paraResposta (Funcionario funcionario) {
        return new FuncionarioResposta(
            funcionario.getId(),
            funcionario.getNome(),
            enderecoMapper.paraResposta(funcionario.getEndereco())
        );
    }
}
