package com.chatometro.chatometro.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.chatometro.chatometro.repository.PunicaoRepository;
import com.chatometro.chatometro.model.Punicao;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PunicaoService {

  @Autowired
  private PunicaoRepository repository;

  public Punicao salvar(String descricao) {
    Punicao p = new Punicao();
    p.setDescricao(descricao);
    p.setDataAplicacao(LocalDateTime.now());

    return repository.save(p);
  }

  public Optional<Punicao> ultimaPunicao() {
    return repository.findTopByOrderByDataAplicacaoDesc();
  }
}