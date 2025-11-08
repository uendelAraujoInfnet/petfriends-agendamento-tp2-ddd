package com.petfriends.agendamento.application.dto;

import com.petfriends.agendamento.domain.model.StatusAgendamento;

import java.time.LocalDateTime;
import java.util.UUID;

public class AgendamentoResponse {

    private UUID id;
    private UUID petId;
    private UUID tutorId;
    private LocalDateTime dataHora;
    private StatusAgendamento status;

    public AgendamentoResponse(UUID id, UUID petId, UUID tutorId,
                               LocalDateTime dataHora, StatusAgendamento status) {
        this.id = id;
        this.petId = petId;
        this.tutorId = tutorId;
        this.dataHora = dataHora;
        this.status = status;
    }

    public UUID getId() { return id; }
    public UUID getPetId() { return petId; }
    public UUID getTutorId() { return tutorId; }
    public LocalDateTime getDataHora() { return dataHora; }
    public StatusAgendamento getStatus() { return status; }
}
