package com.edson.inventiario.grpc;


import com.edson.inventario.grpc.InventarioServiceGrpc;
import com.edson.inventario.grpc.StockRequest;
import com.edson.inventario.grpc.StockResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class InventarioGrpcServiceImpl  extends InventarioServiceGrpc.InventarioServiceImplBase{
    private static final Logger logger = LoggerFactory.getLogger(InventarioGrpcServiceImpl.class);
    @Override
    public void getStock(StockRequest request, StreamObserver<StockResponse> responseObserver){
        logger.info("Respondiendo grpc ");
        int cant = 33; // Acá viene la lógica de negocio
        StockResponse response = StockResponse.newBuilder().setCantidad(cant).build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}