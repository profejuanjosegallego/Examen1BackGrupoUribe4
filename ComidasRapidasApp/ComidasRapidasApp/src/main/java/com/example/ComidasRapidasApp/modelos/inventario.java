package com.example.ComidasRapidasApp.modelos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tabla inventario")
public class inventario {
    

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;
    private String descripcionProductos;
    private Integer cantidadProductos;
    private String nombreProductos;

    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getDescripcionProductos() {
        return descripcionProductos;
    }
    public void setDescripcionProductos(String descripcionProductos) {
        this.descripcionProductos = descripcionProductos;
    }
    public Integer getCantidadProductos() {
        return cantidadProductos;
    }
    public void setCantidadProductos(Integer cantidadProductos) {
        this.cantidadProductos = cantidadProductos;
    }
    public String getNombreProductos() {
        return nombreProductos;
    }
    public void setNombreProductos(String nombreProductos) {
        this.nombreProductos = nombreProductos;
    }
}
