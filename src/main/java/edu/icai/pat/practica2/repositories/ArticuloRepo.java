package edu.icai.pat.practica2.repositories;

import edu.icai.pat.practica2.entity.ModeloArticulo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ArticuloRepo extends CrudRepository<ModeloArticulo, Long> {
    Optional<ModeloArticulo> findByIdArticulo(Long idArticulo);
    ModeloArticulo findByModelo(String modelo);
}
