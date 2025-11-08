package com.petfriends.agendamento.infrastructure.messaging;

import com.petfriends.agendamento.domain.event.DomainEvent;

public interface DomainEventPublisher {
    void publish(DomainEvent event);
}
