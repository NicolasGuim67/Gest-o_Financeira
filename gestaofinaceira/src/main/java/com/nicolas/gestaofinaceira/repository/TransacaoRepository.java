package com.nicolas.gestaofinaceira.repository;

import com.nicolas.gestaofinaceira.models.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao,Long> {

//List<Transacao> findByIdAndNomeAndValorAndDate(Long id);


}
