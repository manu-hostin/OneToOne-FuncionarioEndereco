package com.relacionamento.oneToOne3.model;

import com.relacionamento.oneToOne3.DTO.EnderecoRequisicao;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="funcionario")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Funcionario {
    
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int id;

    @Column(nullable = false)
    private String nome;

    @OneToOne(cascade=CascadeType.ALL)
    private EnderecoRequisicao endereco;

    public Funcionario(String nome, EnderecoRequisicao endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }


}
