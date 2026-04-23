package com.relacionamento.oneToOne3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.relacionamento.oneToOne3.model.Endereco;

public interface EnderecoRepo extends JpaRepository<Endereco, Integer>{
    import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exercicio_2.Ex02_OneToOne.model.Endereco;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long>{
    boolean existsByNumero(int numero);
}
}
