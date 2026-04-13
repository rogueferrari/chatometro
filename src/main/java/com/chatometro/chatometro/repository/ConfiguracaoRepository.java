package com.chatometro.chatometro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chatometro.chatometro.model.Configuracao;

public interface ConfiguracaoRepository extends JpaRepository<Configuracao, Long> {
}