package com.nicolas.gestaofinaceira.models;

import com.nicolas.gestaofinaceira.dtos.TransacaoDTO;

import java.math.BigDecimal;
import java.util.Date;

public class Transacao {
    private Long id;
    private String nome;
    private BigDecimal valor;
    private String tipo;
    private Date data;


    public Transacao(Long id,String nome, BigDecimal valor, String tipo, Date data) {
        this.id = id;
        this.nome = nome;
        this.valor = valor;
        this.tipo = tipo;
        this.data = data;
    }

    public Transacao(TransacaoDTO transacao) {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }
}
