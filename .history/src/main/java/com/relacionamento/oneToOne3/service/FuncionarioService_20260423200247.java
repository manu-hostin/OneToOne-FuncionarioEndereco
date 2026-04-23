package com.relacionamento.oneToOne3.service;

import org.springframework.stereotype.Service;

import com.relacionamento.oneToOne3.mapper.FuncionarioMapper;
import com.relacionamento.oneToOne3.repository.FuncionarioRepo;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.exercicio_2.Ex02_OneToOne.dto.request.FuncionarioRequest;
import com.exercicio_2.Ex02_OneToOne.dto.response.FuncionarioResponse;
import com.exercicio_2.Ex02_OneToOne.mapper.FuncionarioMapper;
import com.exercicio_2.Ex02_OneToOne.model.Funcionario;
import com.exercicio_2.Ex02_OneToOne.repository.EnderecoRepository;
import com.exercicio_2.Ex02_OneToOne.repository.FuncionarioRepository;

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
