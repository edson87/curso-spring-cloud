package com.edson.Configs;

import com.edson.principalcommons.OrdenEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaOrdenEventoConsumer {
    private static final Logger logger = LoggerFactory.getLogger(KafkaOrdenEventoConsumer.class);
    /*
    * Se usa para poder recuperar los mensajes con kafka
    * topics: se declaro en el kafkaOrderEventoProducer
    * groupId: se declaro en el archivo properties que esta en github
     */
    @KafkaListener(topics = "orden-eventos", groupId = "producto-group")
    public void consumir(OrdenEvent ordenEvent){
        System.out.println("<<<<<<<<<<<<Evento Recibido KAFKA>>>>>>>>>>>>>>>" + ordenEvent);
        logger.info("Evento Recibido en KAFKA: ", ordenEvent);
    }

}
