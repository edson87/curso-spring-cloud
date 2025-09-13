package com.edson.Services;

import com.edson.Configs.KafkaInventarioEventProducer;
import com.edson.inventario.grpc.InventarioServiceGrpc;
import com.edson.inventario.grpc.StockRequest;
import com.edson.inventario.grpc.StockResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
public class InventarioClienteService {
    private static final Logger logger = LoggerFactory.getLogger(InventarioClienteService.class);
    @Autowired
    private KafkaInventarioEventProducer kafkaInventario;
   // @GrpcClient("inventario-service")
    //private InventarioServiceGrpc.InventarioServiceBlockingStub inventarioStub;

    public int obtenerStockPorGrpc(Long productoId){
        logger.info("Obteniendo la cantidad de producto con el id de producto: " + productoId);

        /*StockRequest request = StockRequest.newBuilder()
                .setProductoid(productoId)
                .build();
        StockResponse response = inventarioStub.getStock(request);*/
        logger.info("Cantidad del productudo: " + 3);
        kafkaInventario.sendKafkaInventarioEvent("Cantidad del producto obtenida: " + 3);
        //return response.getCantidad();
        return 3;
    }

}
