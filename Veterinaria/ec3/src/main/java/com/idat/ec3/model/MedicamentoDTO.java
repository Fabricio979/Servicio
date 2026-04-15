package com.idat.ec3.model;

public class MedicamentoDTO {
    private Integer idMedicamento;
    private String nombre;
    private Double precio;

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
