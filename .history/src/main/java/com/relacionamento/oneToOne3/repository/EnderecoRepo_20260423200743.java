package com.relacionamento.oneToOne3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.relacionamento.oneToOne3.model.Endereco;

public interface EnderecoRepo extends JpaRepository<Endereco, Integer>{
   
@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long>{
    boolean existsByNumero(int numero);
}
}
