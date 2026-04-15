package com.idat.ec3.model;

public class ProductoDTO {
    private Integer idProducto;
    private String nombre;
    private Double precio;
    private String nombreCategoria;

    // 1. Constructor vacío (El que soluciona tu error)
    public ProductoDTO() {
    }

    // 2. Constructor con parámetros
    public ProductoDTO(Integer idProducto, String nombre, Double precio, String nombreCategoria) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.nombreCategoria = nombreCategoria;
    }

    // --- Getters y Setters ---
    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }
}