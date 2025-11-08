package com.petfriends.agendamento.domain.event;

import com.petfriends.agendamento.domain.model.StatusAgendamento;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public class AgendamentoConfirmadoEvent  implements DomainEvent {

    private final UUID agendamentoId;
    private final UUID petId;
    private final UUID tutorId;
    private final LocalDateTime dataHora;
    private final StatusAgendamento status;
    private final Instant occurredOn;

    public AgendamentoConfirmadoEvent(UUID agendamentoId,
                                      UUID petId,
                                      UUID tutorId,
                                      LocalDateTime dataHora,
                                      StatusAgendamento status)
    {
       this.agendamentoId = agendamentoId;
       this.petId = petId;
       this.tutorId = tutorId;
       this.dataHora = dataHora;
       this.status = status;
       this.occurredOn = Instant.now();
    }

    @Override
    public String eventName() {
        return "Agendamento Confirmado";
    }

    @Override
    public Instant occurredOn() {
        return occurredOn;
    }

    public UUID getAgendamentoId() { return agendamentoId; }
    public UUID getPetId() { return petId; }
    public UUID getTutorId() { return tutorId; }
    public LocalDateTime getDataHora() { return dataHora; }
    public StatusAgendamento getStatus() { return status; }
}
