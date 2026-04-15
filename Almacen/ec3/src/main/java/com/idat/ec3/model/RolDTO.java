package com.idat.ec3.model;

public class RolDTO {
    private Integer id;
    private String nombre;

    // Constructor vacío (Obligatorio para el mapeo en RolDTOService)
    public RolDTO() {
    }

    // Constructor con parámetros (Usado en el flujo de mapeo con lambdas)
    public RolDTO(Integer id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
