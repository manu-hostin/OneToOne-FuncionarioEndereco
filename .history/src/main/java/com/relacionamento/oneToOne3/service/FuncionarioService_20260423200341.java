package com.relacionamento.oneToOne3.service;

import org.springframework.stereotype.Service;

import com.relacionamento.oneToOne3.DTO.FuncionarioRequisicao;
import com.relacionamento.oneToOne3.DTO.FuncionarioResposta;
import com.relacionamento.oneToOne3.mapper.FuncionarioMapper;
import com.relacionamento.oneToOne3.model.Funcionario;
import com.relacionamento.oneToOne3.repository.EnderecoRepo;
import com.relacionamento.oneToOne3.repository.FuncionarioRepo;

import lombok.RequiredArgsConstructor;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepo funcionarioRepository;
    private final EnderecoRepo enderecoRepository;
    private final FuncionarioMapper funcionarioMapper;

    public FuncionarioResposta create(FuncionarioRequisicao request) {
        if (enderecoRepository.existsByNumero(request.endereco().numero())) {
            throw new RuntimeException("Endereço já cadastrado");
        }

        Funcionario funcionario = funcionarioMapper.paraEntidade(request);
        funcionario.getEndereco().setFuncionario(funcionario);
        return funcionarioMapper.paraResposta(funcionarioRepository.save(funcionario));
    }

    public FuncionarioResposta findById(Long id) {
        Funcionario funcionario = funcionarioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Funcionario não encontrado!"));
        return funcionarioMapper.paraResposta(funcionario);
    }
}
