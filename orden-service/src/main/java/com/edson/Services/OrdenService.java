package com.edson.Services;

import com.edson.Configs.KafkaOrderEventoProducer;
import com.edson.Configs.OrdenEventPublisher;
import com.edson.Configs.ProductoClient;
import com.edson.DTOs.Producto;
import com.edson.Models.Orden;
import com.edson.Repositories.OrdenRepository;
import com.edson.principalcommons.OrdenEvent;
import com.netflix.discovery.converters.Auto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RequiredArgsConstructor
@Service
public class OrdenService {
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private OrdenRepository ordenRepository;

    private final ProductoClient productoClient;

    @Autowired
    private OrdenEventPublisher eventPublisher;

    @Autowired
    private KafkaOrderEventoProducer kafkaProducer;

    private static final Logger logger = LoggerFactory.getLogger(OrdenService.class);

    @CircuitBreaker(name = "productServiceCB", fallbackMethod = "fallbackObtenerProducto")
    public Orden registrarOrden(Orden orden){
        //Todo: Este comentado llama a un servicio de producto directamente
          //String productoUrl = "http://localhost:8091/producto/" + orden.getProductoid();
          //Producto producto = restTemplate.getForObject(productoUrl, Producto.class);

        //Todo: Este codigo llama a producto usando el servidor eureka
        Producto producto = productoClient.obtenerProducto(orden.getProductoid());
        if (producto == null){
            throw new RuntimeException("Producto no encontrado");
        }
        orden.setTotal(producto.getPrecio() * orden.getCantidad());
        Orden ordenGuardar = ordenRepository.save(orden);
        logger.info("!!!!!!! Orden Guardada !!!!!!!", ordenGuardar);
        System.out.println("<<<<<<<< Orden Guardada >>>>>>>>" + ordenGuardar);
        System.out.println("<<<<<<<< Entrando a RABBITMQ >>>>>>>>" );
        logger.info("!!!!!!! Entrando a RabbitMQ !!!!!!!");
        //Con rabbitMQ
        eventPublisher.publicOrdenEvento(
                new OrdenEvent(ordenGuardar.getId(),
                            ordenGuardar.getProductoid(),
                        ordenGuardar.getCantidad()
                )
        );
        System.out.println("<<<<<<<< FIN RABBITMQ >>>>>>>>" );
        logger.info("!!!!!!! Salientdo de RabbitMQ !!!!!!!");
        logger.info("!!!!!!! Entrando a Kafka !!!!!!!");
        System.out.println("<<<<<<<< Entrando a KAFKA >>>>>>>>" );
        //Con Apache Kafka
        kafkaProducer.enviarOrdenEvento(
                new OrdenEvent(ordenGuardar.getId(),
                    ordenGuardar.getProductoid(),
                    ordenGuardar.getCantidad()
                )
        );

        System.out.println("<<<<<<<< FIN RABBITMQ >>>>>>>>" );
        logger.info("!!!!!!! Saliendo de RabbitMQ !!!!!!!");
        return ordenGuardar;
    }

    public List<Orden> getAll(){
        return ordenRepository.findAll();
    }

    public Orden ordenPorId(Long id){
        return ordenRepository.findById(id).orElseThrow(() -> new RuntimeException("Orden no encontrada"));
    }

    public Orden fallbackObtenerProducto(Orden orden, Throwable throwable){
        System.out.println("Ocurrio un error al querer registrar una orden" + throwable.getMessage());
        Orden fallbackOrden = new Orden();
        fallbackOrden.setProductoid(orden.getProductoid());
        fallbackOrden.setCantidad(orden.getCantidad());
        fallbackOrden.setTotal(-1.0);
        return ordenRepository.save(fallbackOrden);
    }
}
