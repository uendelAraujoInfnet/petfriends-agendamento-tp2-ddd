package com.petfriends.agendamento.infrastructure.persistence;

import com.petfriends.agendamento.domain.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AgendamentoJpaRepository extends JpaRepository<Agendamento, UUID> {
}