package com.petfriends.agendamento.infrastructure.persistence;

import com.petfriends.agendamento.domain.model.Agendamento;
import com.petfriends.agendamento.domain.repository.AgendamentoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AgendamentoRepositoryImpl implements AgendamentoRepository {

    private final AgendamentoJpaRepository jpaRepository;

    public AgendamentoRepositoryImpl(AgendamentoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Agendamento salvar(Agendamento agendamento) {
        return jpaRepository.save(agendamento);
    }

    @Override
    public Optional<Agendamento> buscarPorId(UUID id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Agendamento> listarTodos() {
        return jpaRepository.findAll();
    }
}
