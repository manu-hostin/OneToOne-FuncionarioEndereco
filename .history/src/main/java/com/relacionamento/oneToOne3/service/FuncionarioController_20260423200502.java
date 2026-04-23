package com.relacionamento.oneToOne3.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.relacionamento.oneToOne3.DTO.FuncionarioRequisicao;
import com.relacionamento.oneToOne3.DTO.FuncionarioResposta;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/funcionarios")
public class FuncionarioController {
    
    private final FuncionarioService funcionarioService;

    @PostMapping
    public ResponseEntity<FuncionarioResposta> create(@Valid @RequestBody FuncionarioRequisicao request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(funcionarioService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponse> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(funcionarioService.findById(id));
    }
}
