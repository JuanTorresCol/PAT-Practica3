package edu.icai.pat.practica2.service;

import edu.icai.pat.practica2.entity.Carrito;
import edu.icai.pat.practica2.entity.LineaCarrito;
import edu.icai.pat.practica2.entity.ModeloArticulo;
import edu.icai.pat.practica2.repositories.ArticuloRepo;
import edu.icai.pat.practica2.repositories.CarritoRepo;
import edu.icai.pat.practica2.repositories.LineaCarritoRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ControladorService {
    @Autowired
    ArticuloRepo articuloRepo;
    @Autowired
    LineaCarritoRepo lineaCarritoRepo;
    @Autowired
    CarritoRepo carritoRepo;

    @Transactional
    public ModeloArticulo crea(ModeloArticulo modeloArticulo, BindingResult result){
        if(result.hasErrors()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        if(articuloRepo.findByIdArticulo(modeloArticulo.idArticulo).isPresent()){ // no permito que haya dos artículos con el mismo id
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }

        articuloRepo.save(modeloArticulo);

        if(carritoRepo.findByIdUsuario("jTorres") == null){
            Carrito carrito = new Carrito();
            carritoRepo.save(carrito);
        }

        Carrito carrito = carritoRepo.findByIdUsuario("jTorres");

        LineaCarrito nuevaLinea = new LineaCarrito();
        nuevaLinea.setIdArticulo(modeloArticulo);
        nuevaLinea.setIdCarrito(carrito);
        nuevaLinea.setCantidad(1);
        nuevaLinea.setPrecioUnidad(modeloArticulo.precioUnidad);
        nuevaLinea.setPrecioTotal();

        lineaCarritoRepo.save(nuevaLinea);

        carrito.updatePrecio(nuevaLinea.precioTotal);

        carritoRepo.save(carrito);

        return modeloArticulo;
    }

    public ModeloArticulo getArticuloRepo(String nombre){
        if(articuloRepo.findByModelo(nombre)!=null) {
            return articuloRepo.findByModelo(nombre);
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    public ArrayList<LineaCarrito> getAll(){
        return (ArrayList<LineaCarrito>) lineaCarritoRepo.findAll();
    }

    @Transactional
    public ModeloArticulo incrementaArticulo(String nombre, Integer inc){
        ModeloArticulo modeloArticulo = articuloRepo.findByModelo(nombre);

        if(modeloArticulo==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        LineaCarrito lineaCarrito = lineaCarritoRepo.findByIdArticulo(modeloArticulo);
        lineaCarrito.setCantidad(lineaCarrito.cantidad+inc);
        lineaCarrito.setPrecioTotal();

        lineaCarritoRepo.save(lineaCarrito);

        return modeloArticulo;
    }

    @Transactional
    public void borraArticulo(String nombre){
        if(articuloRepo.findByModelo(nombre)==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        // como esta configurado delete cascade debería de eliminarse también la línea de pedido
        articuloRepo.delete(articuloRepo.findByModelo(nombre));
    }
}
