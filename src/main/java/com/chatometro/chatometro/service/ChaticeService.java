package com.chatometro.chatometro.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.chatometro.chatometro.repository.ChaticeRepository;
import com.chatometro.chatometro.model.Configuracao;
import com.chatometro.chatometro.model.Chatice;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChaticeService {

  @Autowired
  private ChaticeRepository repository;

  @Autowired
  private ConfiguracaoService configService;

  public void verificarResetAutomatico() {

    Configuracao config = configService.getConfig();

    LocalDateTime agora = LocalDateTime.now();
    LocalDateTime limite = config.getInicioCiclo()
        .plusDays(config.getDiasReset());

    if (agora.isAfter(limite)) {
      repository.deleteAll();
      configService.resetarCiclo();
    }
  }

  public Chatice salvar(String motivo) {
    verificarResetAutomatico();

    Chatice c = new Chatice();
    c.setMotivo(motivo);
    c.setDataCriacao(LocalDateTime.now());

    return repository.save(c);
  }

  public List<Chatice> listar() {
    verificarResetAutomatico();
    return repository.findAll();
  }

  public int getTotal() {
    verificarResetAutomatico();
    return repository.findAll().size();
  }

  public void resetarManual() {
    repository.deleteAll();
    configService.resetarCiclo();
  }
}