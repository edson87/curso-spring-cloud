package com.edson.Configs;

import com.edson.principalcommons.OrdenEvent;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class OrdenEventPublisher {
    private final RabbitTemplate rabbitTemplate;
    private static final Logger logger = LoggerFactory.getLogger(OrdenEventPublisher.class);
    public void publicOrdenEvento(OrdenEvent evento){
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                evento
        );
        System.out.println("<<<<<<<<<<<<< Evento Publicado >>>>>>>" + evento);
        logger.info("Evento Publicado en RabbitMQ ", evento);
    }
}
