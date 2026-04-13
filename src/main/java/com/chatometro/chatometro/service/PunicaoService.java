package com.chatometro.chatometro.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.chatometro.chatometro.repository.PunicaoRepository;
import com.chatometro.chatometro.repository.ChaticeRepository;
import com.chatometro.chatometro.model.Punicao;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PunicaoService {

  @Autowired
  private PunicaoRepository repository;

  @Autowired
  private ChaticeRepository chaticeRepository;

  @Autowired
  private ConfiguracaoService configService;

  public Punicao aplicarPunicao(String descricao) {

    // 1. salva punição
    Punicao p = new Punicao();
    p.setDescricao(descricao);
    p.setDataAplicacao(LocalDateTime.now());
    repository.save(p);

    // 2. reseta chatômetro
    chaticeRepository.deleteAll();

    // 3. reinicia ciclo de tempo
    configService.resetarCiclo();

    return p;
  }

  public Optional<Punicao> ultimaPunicao() {
    return repository.findTopByOrderByDataAplicacaoDesc();
  }
}