package com.edson.Configs;

import com.edson.DTOs.Producto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "producto-service")
public interface ProductoClient {
    @GetMapping("/producto/{identificador}")
    Producto obtenerProducto(@PathVariable("identificador") Long id);
}
