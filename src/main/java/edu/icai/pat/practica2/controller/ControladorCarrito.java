package edu.icai.pat.practica2.controller;

import edu.icai.pat.practica2.entity.Carrito;
import edu.icai.pat.practica2.entity.ModeloArticulo;
import edu.icai.pat.practica2.service.ControladorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
public class ControladorCarrito {

    @Autowired
    ControladorService controladorService;
    Carrito carrito = new Carrito();
    @PostMapping("/api/carrito") @ResponseStatus(HttpStatus.CREATED)
    public ModeloArticulo crea(@RequestBody ModeloArticulo articuloNuevo, BindingResult result) {
        return controladorService.crea(articuloNuevo, result);
    }

    @GetMapping("/api/carrito/{articuloNombre}")
    public ModeloArticulo articulo(@PathVariable String articuloNombre) {
        return controladorService.getArticuloRepo(articuloNombre);
    }

    @PutMapping("/api/carrito/{nombreArticulo}/incremento/{incremento}")
    public ModeloArticulo incrementa(@PathVariable String nombreArticulo, @PathVariable Integer incremento) {
        return controladorService.incrementaArticulo(nombreArticulo, incremento);
    }

    @DeleteMapping("/api/carrito/borrar/{nombre}")
    public void borrar(@PathVariable String nombre) {
        controladorService.borraArticulo(nombre);
    }
}

