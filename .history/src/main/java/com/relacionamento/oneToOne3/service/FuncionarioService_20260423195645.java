package com.relacionamento.oneToOne3.service;

import org.springframework.stereotype.Service;

import com.relacionamento.oneToOne3.mapper.FuncionarioMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {
    
    private final FuncionarioMapper mapper;
    

}
