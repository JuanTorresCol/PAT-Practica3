package edu.icai.pat.practica2.repositories;

import edu.icai.pat.practica2.entity.LineaCarrito;
import edu.icai.pat.practica2.entity.ModeloArticulo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface LineaCarritoRepo extends CrudRepository<LineaCarrito, Long> {
    LineaCarrito findByIdArticulo(ModeloArticulo idArticulo);
    List<LineaCarrito> findAll();
}
