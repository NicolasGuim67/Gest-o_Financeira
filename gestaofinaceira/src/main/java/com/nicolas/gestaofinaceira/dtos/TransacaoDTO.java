package com.nicolas.gestaofinaceira.dtos;

import com.nicolas.gestaofinaceira.models.Transacao;

import java.math.BigDecimal;
import java.util.Date;

public record TransacaoDTO(String nome, String tipo, BigDecimal valor, Date data) {
public TransacaoDTO(Transacao entity){
    this(
            entity.getNome(),
            entity.getTipo(),
            entity.getValor(),
            entity.getData()
    );
}

}
