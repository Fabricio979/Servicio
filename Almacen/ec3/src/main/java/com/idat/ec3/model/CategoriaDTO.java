package com.idat.ec3.model;

public class CategoriaDTO {
    private Integer idCategoria;
    private String nombre;

    // 1. Constructor vacío (Obligatorio para Spring y para instanciar sin datos iniciales)
    public CategoriaDTO() {
    }

    // 2. Constructor con parámetros (Opcional, pero útil)
    public CategoriaDTO(Integer idCategoria, String nombre) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
    }

    // --- Getters y Setters ---
    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}