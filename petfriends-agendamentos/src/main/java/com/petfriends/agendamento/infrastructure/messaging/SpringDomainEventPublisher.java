package com.petfriends.agendamento.infrastructure.messaging;

import com.petfriends.agendamento.domain.event.DomainEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class SpringDomainEventPublisher implements DomainEventPublisher {

    private static final Logger LOGGER = LoggerFactory.getLogger(SpringDomainEventPublisher.class);

    private final ApplicationEventPublisher applicationEventPublisher;

    public SpringDomainEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public void publish(DomainEvent event) {
        // Aqui depois eu posso adaptar para enviar para Kafka, RabbitMQ, etc.
        LOGGER.info("Publicando evento de domínio: {} - occurredOn={}",
                event.eventName(), event.occurredOn());

        applicationEventPublisher.publishEvent(event);
    }
}
