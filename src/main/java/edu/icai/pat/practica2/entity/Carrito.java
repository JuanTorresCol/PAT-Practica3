package edu.icai.pat.practica2.entity;

import jakarta.persistence.*;

@Entity
public class Carrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long idCarrito;
    @Column
    public String idUsuario = "jTorres";
    @Column
    public String emailUsuario = "jtorres@gmail.com";
    @Column
    public Integer totalPrecio = 0;

    public void updatePrecio(Integer inc){
        totalPrecio+=inc;
    }
}
