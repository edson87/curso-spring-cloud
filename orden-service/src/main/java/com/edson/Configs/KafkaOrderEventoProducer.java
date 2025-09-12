package com.edson.Configs;

import com.edson.principalcommons.OrdenEvent;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class KafkaOrderEventoProducer {
    private final KafkaTemplate<String, OrdenEvent> kafkaTemplate;
    private static final Logger logger = LoggerFactory.getLogger(KafkaOrderEventoProducer.class);
    /*
    * se usa para poder publicar los mensajes
     */
    public void enviarOrdenEvento(OrdenEvent ordenEvent){
        kafkaTemplate.send("orden-eventos", ordenEvent);
        System.out.println("<<<<<<<<< Evento Enviado KAFKA >>>>>>>>>>>>>" + ordenEvent);
        logger.info("Evento enviado a Kafka ", ordenEvent);
    }
}
