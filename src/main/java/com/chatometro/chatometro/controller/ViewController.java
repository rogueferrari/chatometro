package com.chatometro.chatometro.controller;

import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import com.chatometro.chatometro.service.ChaticeService;
import com.chatometro.chatometro.service.ConfiguracaoService;
import com.chatometro.chatometro.service.PunicaoService;
import java.time.LocalDateTime;
import java.time.Duration;

@Controller
public class ViewController {

  @Autowired
  private ChaticeService service;

  @Autowired
  private ConfiguracaoService configService;

  @Autowired
  private PunicaoService punicaoService;

  @GetMapping("/")
  public String index(Model model) {

    var config = configService.getConfig();

    int total = service.getTotal();
    int limite = config.getLimiteChatometro();

    int porcentagem = (total * 100) / limite;

    var lista = service.listar();
    var ultimaPunicao = punicaoService.ultimaPunicao().orElse(null);

    // boolean estourou = porcentagem >= 100;
    // boolean mostrarPunicao = estourou;

    LocalDateTime fim = config.getInicioCiclo()
        .plusDays(config.getDiasReset());

    long diasRestantes = Duration.between(LocalDateTime.now(), fim).toDays();

    model.addAttribute("total", total);
    model.addAttribute("limite", limite);
    model.addAttribute("porcentagem", porcentagem);
    model.addAttribute("lista", lista);
    model.addAttribute("ultimaPunicao", ultimaPunicao);
    model.addAttribute("diasRestantes", diasRestantes);

    return "index";
  }
}