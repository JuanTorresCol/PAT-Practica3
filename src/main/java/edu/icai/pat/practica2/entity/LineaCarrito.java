package edu.icai.pat.practica2.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
public class LineaCarrito {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    public Long idLineaCarrito;

    @ManyToOne(optional=false)
    @JoinColumn(name = "idCarrito", nullable = false)
    public Carrito idCarrito;

    @ManyToOne(optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "idArticulo", nullable = false)
    public ModeloArticulo idArticulo;

    @Column(nullable = false)
    public Integer precioUnidad;

    @Column(nullable = false)
    public Integer cantidad;

    @Column
    public Integer precioTotal;

    public void setIdCarrito(Carrito idCarrito){
        this.idCarrito = idCarrito;
    }
    public void setIdArticulo(ModeloArticulo idArticulo){
        this.idArticulo = idArticulo;
    }
    public void setPrecioUnidad(Integer precioUnidad){
        this.precioUnidad = precioUnidad;
    }
    public void setCantidad(Integer cantidad){
        this.cantidad = cantidad;
    }
    public void setPrecioTotal(){
        this.precioTotal = precioUnidad*cantidad;
    }
}
