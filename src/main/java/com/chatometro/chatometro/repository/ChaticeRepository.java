package com.chatometro.chatometro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chatometro.chatometro.model.Chatice;

public interface ChaticeRepository extends JpaRepository<Chatice, Long> {
}