package com.relacionamento.oneToOne3.DTO;

public record FuncionarioResposta(

    int id,

    String nome,

    EnderecoResposta endereco

) {

    public FuncionarioResposta(int id2, String nome2, EnderecoRequisicao endereco2) {
        //TODO Auto-generated constructor stub
    }}
