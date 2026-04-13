package com.chatometro.chatometro.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import com.chatometro.chatometro.service.ChaticeService;
import com.chatometro.chatometro.service.PunicaoService;
import java.util.Map;

@RestController
@RequestMapping("/chatometro")
public class ChaticeController {

  @Autowired
  private ChaticeService service;

  @Autowired
  private PunicaoService punicaoService;

  @PostMapping
  public void adicionar(@RequestBody Map<String, String> body) {
    service.salvar(body.get("motivo"));
  }

  @DeleteMapping("/reset")
  public void resetar() {
    service.resetarManual();
  }

  @PostMapping("/punicao")
  public void aplicarPunicao(@RequestBody Map<String, String> body) {
    punicaoService.aplicarPunicao(body.get("descricao"));
  }
}