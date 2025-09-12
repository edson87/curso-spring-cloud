package com.edson.Controllers;

import com.edson.Models.Orden;
import com.edson.Services.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orden")
public class OrdenController {
    @Autowired
    private OrdenService ordenService;

    @GetMapping
    private List<Orden> obtenerTodos(){
        return ordenService.getAll();
    }

    @GetMapping("/{id}")
    public Orden ordenPorId(@PathVariable("id") Long id){
        return ordenService.ordenPorId(id);
    }

    @PostMapping()
    public Orden registrar(@RequestBody Orden orden){
        return ordenService.registrarOrden(orden);
    }
}
