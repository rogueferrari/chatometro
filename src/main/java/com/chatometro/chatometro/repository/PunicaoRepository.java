package com.chatometro.chatometro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chatometro.chatometro.model.Punicao;
import java.util.Optional;

public interface PunicaoRepository extends JpaRepository<Punicao, Long> {
  Optional<Punicao> findTopByOrderByDataAplicacaoDesc();
}