package com.edson.Services;


import com.edson.Models.Producto;
import com.edson.Repositories.ProductoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    private static final Logger logger = LoggerFactory.getLogger(ProductoService.class);

    @Autowired
    private ProductoRepository repository;
    public Producto registrar(Producto prod){
        logger.info("Producto registrado: ", prod);
        return repository.save(prod);
    }

    public Producto getById(Long id){
        logger.info("Se optubo el producto con el id: ", id);
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }
    public List<Producto> getAll(){
        logger.info("Se optubo todos los productos");
        return repository.findAll();
    }
}
