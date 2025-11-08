package com.petfriends.agendamento.domain.repository;

import com.petfriends.agendamento.domain.model.Agendamento;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AgendamentoRepository {

    Agendamento salvar(Agendamento agendamento);

    Optional<Agendamento> buscarPorId(UUID id);

    List<Agendamento> listarTodos();
}
