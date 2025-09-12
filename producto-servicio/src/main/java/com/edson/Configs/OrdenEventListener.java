package com.edson.Configs;

import com.edson.principalcommons.OrdenEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
public class OrdenEventListener {
    private static final Logger logger = LoggerFactory.getLogger(OrdenEventListener.class);

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void handlerOrdenEvento(OrdenEvent ordenEvent){
        System.out.printf("<<<<<<< Evento Recivido desde RabbitMQ >>>>>>>>> %s%n", ordenEvent);
        //Aca se realizara todo el proceso que uno necesita hacer con el mensaje recibido
        logger.info("Evento Recivido desde RabbitMQ:", ordenEvent);
    }
}
