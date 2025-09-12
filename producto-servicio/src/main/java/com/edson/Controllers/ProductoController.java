package com.edson.Controllers;

import com.edson.Models.Producto;
import com.edson.Services.InventarioClienteService;
import com.edson.Services.ProductoService;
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
        return inventarioClienteService.obtenerStockPorGrpc(id);
    }
}
