package com.nicolas.gestaofinaceira.services;


import com.nicolas.gestaofinaceira.dtos.TransacaoDTO;
import com.nicolas.gestaofinaceira.models.Transacao;
import com.nicolas.gestaofinaceira.repository.TransacaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.List;

import static java.util.Arrays.stream;

@Service
@EnableTransactionManagement


public class TransacaoService {
    @Autowired
    private TransacaoRepository transacaoRepository;
@Transactional
    public Transacao getTransacaoById(Long id) {
        return transacaoRepository.getById(id);
    }
@Transactional
    public List<TransacaoDTO>  findAll(){
        return transacaoRepository.findAll()
            .stream()
            .map(TransacaoDTO::new)
            .toList();

    }

    @Transactional
    public Transacao findTransacaoById(Long id) {
        return transacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trasancao não encontrado"));


    }

    public void  createTransacao(TransacaoDTO transacao) {
        Transacao entity = new Transacao(transacao);


        transacaoRepository.save(entity);

    }

    public void deleteTrancao(Long id){

    transacaoRepository.deleteById(id);
    }


}
