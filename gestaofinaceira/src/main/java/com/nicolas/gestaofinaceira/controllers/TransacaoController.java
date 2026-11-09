package com.nicolas.gestaofinaceira.controllers;


import com.nicolas.gestaofinaceira.models.Transacao;
import com.nicolas.gestaofinaceira.repository.TransacaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/finance")
public class TransacaoController {
    @Autowired

    private TransacaoRepository transacaoRepository;


    @PostMapping("/v1/finance")
    public ResponseEntity<Transacao> createTransacao(){
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

//    @PostMapping
//    public Transacao createTrasacao(@RequestBody Transacao transacao) {
//        return transacaoRepository.save(transacao);
//
//    }


    @GetMapping("/lista")
    public List<Transacao> list() {
        return transacaoRepository.findAll();
    }

    @PutMapping("/id")
    public Transacao updateTransacao(@PathVariable Long id, @RequestBody Transacao transacao) {
        Transacao trasacao = transacaoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Trasancao não encontrado"));

        transacao.setNome(transacao.getNome());
        transacao.setValor(transacao.getValor());

        return transacaoRepository.save(transacao);
    }

    @DeleteMapping("/{id}")
    public void deleteTransacao(@PathVariable Long id) {
        transacaoRepository.deleteById(id);


    }
}