package com.relacionamento.oneToOne3.controller;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final EnderecoRepository enderecoRepository;
    private final FuncionarioMapper funcionarioMapper;

    public FuncionarioResponse create(FuncionarioRequest request) {
        if (enderecoRepository.existsByNumero(request.endereco().numero())) {
            throw new RuntimeException("Endereço já cadastrado");
        }

        Funcionario funcionario = funcionarioMapper.paraEntidade(request);
        funcionario.getEndereco().setFuncionario(funcionario);
        return funcionarioMapper.paraResposta(funcionarioRepository.save(funcionario));
    }

    public FuncionarioResponse findById(Long id) {
        Funcionario funcionario = funcionarioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Funcionario não encontrado!"));
        return funcionarioMapper.paraResposta(funcionario);
    }
}
