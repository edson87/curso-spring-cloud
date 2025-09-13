package com.edson.Controllers;

import com.edson.Models.Producto;
import com.edson.Services.InventarioClienteService;
import com.edson.Services.ProductoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/producto")
public class ProductoController {
    @Autowired
    private ProductoService productoService;
    @Autowired
    private InventarioClienteService inventarioClienteService;
    private static final Logger logger = LoggerFactory.getLogger(ProductoController.class);

    @GetMapping
    public List<Producto> getAll(){
        return productoService.getAll();
    }

    @GetMapping("/{identificador}")
    public Producto getProducto(@PathVariable("identificador") Long id){
        return productoService.getById(id);
    }

    @PostMapping()
    public Producto crear(@RequestBody Producto producto){
        return productoService.registrar(producto);
    }

    @GetMapping("/stock/{id}")
    public int getProductoStock(@PathVariable Long id){
        logger.info("Entro a el controlador de productos stock");
        return inventarioClienteService.obtenerStockPorGrpc(id);
    }
}
