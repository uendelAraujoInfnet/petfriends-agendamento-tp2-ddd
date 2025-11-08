package com.petfriends.agendamento.domain.model;

import com.petfriends.agendamento.domain.event.AgendamentoConfirmadoEvent;
import com.petfriends.agendamento.domain.event.DomainEvent;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "agendamentos")
public class Agendamento {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "pet_id", nullable = false)
    private UUID petId;

    @Column(name = "tutor_id", nullable = false)
    private UUID tutorId;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StatusAgendamento status;

    @Transient
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    protected Agendamento() {}

    private Agendamento(UUID id, UUID petId, UUID tutorId, LocalDateTime dataHora) {
        this.id = id;
        this.petId = petId;
        this.tutorId = tutorId;
        this.dataHora = dataHora;
        this.status = StatusAgendamento.PENDENTE;
    }

    public static Agendamento criarNovo(UUID id, UUID petId, UUID tutorId, LocalDateTime dataHora) {
        if(dataHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Agendamento não pode ser em data passada.");
        }
        return new Agendamento(UUID.randomUUID(), petId, tutorId, dataHora);
    }

    public void confirmar(){
        if (this.status != StatusAgendamento.PENDENTE) {
            throw new IllegalStateException("Somente agendamentos pendentes podem ser confirmados.");
        }

        this.status = StatusAgendamento.CONFIRMADO;

        domainEvents.add(new AgendamentoConfirmadoEvent(
                this.id,
                this.petId,
                this.tutorId,
                this.dataHora,
                this.status
        ));
    }

    public List<DomainEvent> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }

    public void limparDomainEvents() {
        domainEvents.clear();
    }

    public UUID getId() { return id; }
    public UUID getPetId() { return petId; }
    public UUID getTutorId() { return tutorId; }
    public LocalDateTime getDataHora() { return dataHora; }
    public StatusAgendamento getStatus() { return status; }
}
