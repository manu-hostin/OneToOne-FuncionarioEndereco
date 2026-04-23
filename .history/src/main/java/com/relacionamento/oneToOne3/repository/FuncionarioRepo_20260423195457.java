package com.relacionamento.oneToOne3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.relacionamento.oneToOne3.model.Funcionario;

public interface FuncionarioRepo extends JpaRepository<Funcionario, Integer>{
    
}
