package edu.icai.pat.practica2.repositories;

import edu.icai.pat.practica2.entity.Carrito;
import org.springframework.data.repository.CrudRepository;

public interface CarritoRepo extends CrudRepository<Carrito, Long> {
    Carrito findByIdUsuario(String idUsuario);
}
