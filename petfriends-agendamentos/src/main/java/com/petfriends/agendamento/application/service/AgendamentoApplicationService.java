package com.petfriends.agendamento.application.service;

import com.petfriends.agendamento.application.dto.AgendamentoResponse;
import com.petfriends.agendamento.application.dto.CriarAgendamentoRequest;
import com.petfriends.agendamento.domain.event.DomainEvent;
import com.petfriends.agendamento.domain.model.Agendamento;
import com.petfriends.agendamento.domain.repository.AgendamentoRepository;
import com.petfriends.agendamento.infrastructure.messaging.DomainEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class AgendamentoApplicationService {

    private final AgendamentoRepository agendamentoRepository;
    private final DomainEventPublisher eventPublisher;

    public AgendamentoApplicationService(AgendamentoRepository agendamentoRepository,
                                         DomainEventPublisher eventPublisher) {
        this.agendamentoRepository = agendamentoRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public AgendamentoResponse criarAgendamento(CriarAgendamentoRequest request) {
        Agendamento agendamento = Agendamento.criarNovo(
                UUID.randomUUID(),
                request.getPetId(),
                request.getTutorId(),
                request.getDataHora()

        );

        agendamento = agendamentoRepository.salvar(agendamento);

        publicarEventos(agendamento);

        return toResponse(agendamento);
    }

    @Transactional
    public AgendamentoResponse confirmarAgendamento(UUID agendamentoId) {
        Agendamento agendamento = agendamentoRepository.buscarPorId(agendamentoId)
                .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado"));

        agendamento.confirmar();

        agendamento = agendamentoRepository.salvar(agendamento);

        publicarEventos(agendamento);

        return toResponse(agendamento);
    }

    @Transactional(readOnly = true)
    public List<AgendamentoResponse> listarTodos() {
        return agendamentoRepository.listarTodos().stream()
                .map(this::toResponse)
                .toList();
    }

    private AgendamentoResponse toResponse(Agendamento agendamento) {
        return new AgendamentoResponse(
                agendamento.getId(),
                agendamento.getPetId(),
                agendamento.getTutorId(),
                agendamento.getDataHora(),
                agendamento.getStatus()
        );
    }

    private void publicarEventos(Agendamento agendamento) {
        for (DomainEvent event : agendamento.getDomainEvents()) {
            eventPublisher.publish(event);
        }
        agendamento.limparDomainEvents();
    }
}
