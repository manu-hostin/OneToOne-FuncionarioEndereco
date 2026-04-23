package com.relacionamento.oneToOne3.mapper;

import org.springframework.stereotype.Component;

import com.relacionamento.oneToOne3.DTO.EnderecoRequisicao;
import com.relacionamento.oneToOne3.DTO.EnderecoResposta;
import com.relacionamento.oneToOne3.model.Endereco;

import lombok.RequiredArgsConstructor;

@Component
public class EnderecoMapper {

    public Endereco paraEntidade(EnderecoRequisicao req) {
        return new Endereco(
            req.rua(),
            req.numero()
        );
    }

    public EnderecoResposta paraResposta(Endereco endereco) {
        return new EnderecoResposta(
            endereco.getRua(),
            endereco.getNumero()
        );
    }
}
