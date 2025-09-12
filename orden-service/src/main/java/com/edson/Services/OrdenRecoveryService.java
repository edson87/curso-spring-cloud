package com.edson.Services;

import com.edson.Configs.ProductoClient;
import com.edson.DTOs.Producto;
import com.edson.Models.Orden;
import com.edson.Repositories.OrdenRepository;
import feign.FeignException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class OrdenRecoveryService {
    @Autowired
    private OrdenRepository ordenRepository;

    private final ProductoClient productoClient;

    public void recuperacionOrdenesPendientes(){
        System.out.println("Recuperando ordenes pendientes desde la DB");
        List<Orden> ordenesPendientes = ordenRepository.findByTotal(-1.0);
        for(Orden orden : ordenesPendientes){
            try{
                Producto producto = productoClient.obtenerProducto(orden.getProductoid());
                orden.setTotal(producto.getPrecio() * orden.getCantidad());
                ordenRepository.save(orden);
            }catch (FeignException e){
                System.out.println(e);
                ordenRepository.delete(orden);
                System.out.println("Error al recuperar la orden, producto no existente %d, se descarta" + orden.getId());
            }
        }
        System.out.println("Se finalizo la recuperacion de ordenes");
    }
}
