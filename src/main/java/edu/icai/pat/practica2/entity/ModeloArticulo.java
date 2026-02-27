package edu.icai.pat.practica2.entity;

import jakarta.persistence.*;

@Entity
public class ModeloArticulo{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long idArticulo;

    @Column(nullable = false, unique = true)
    public String modelo;

    @Column(nullable = false)
    public String descripcion;

    @Column(nullable = false)
    public Integer precioUnidad;
}
