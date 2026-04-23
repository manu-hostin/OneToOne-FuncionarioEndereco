package com.relacionamento.oneToOne3.service;

import org.springframework.stereotype.Service;

import com.relacionamento.oneToOne3.mapper.FuncionarioMapper;
import com.relacionamento.oneToOne3.repository.FuncionarioRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {
    
    private final FuncionarioMapper mapper;
    private final FuncionarioRepo repo;

    

}
