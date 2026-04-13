package com.chatometro.chatometro.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.chatometro.chatometro.repository.ConfiguracaoRepository;
import com.chatometro.chatometro.model.Configuracao;
import java.time.LocalDateTime;

@Service
public class ConfiguracaoService {

  @Autowired
  private ConfiguracaoRepository repository;

  public Configuracao getConfig() {
    return repository.findAll().stream().findFirst()
        .orElseGet(() -> {
          Configuracao c = new Configuracao();
          c.setLimiteChatometro(10);
          c.setDiasReset(7);
          c.setInicioCiclo(LocalDateTime.now());
          return repository.save(c);
        });
  }

  public void resetarCiclo() {
    Configuracao c = getConfig();
    c.setInicioCiclo(LocalDateTime.now());
    repository.save(c);
  }
}