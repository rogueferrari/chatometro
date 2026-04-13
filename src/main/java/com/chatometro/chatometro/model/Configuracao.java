package com.chatometro.chatometro.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Configuracao {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private int limiteChatometro;
  private int diasReset;
  private LocalDateTime inicioCiclo;
}