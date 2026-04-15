package com.idat.ec3.model;

public class InventarioDTO {
    private String nombreProducto;
    private Integer stock;

    public InventarioDTO() {}

    public InventarioDTO(String nombreProducto, Integer stock) {
        this.nombreProducto = nombreProducto;
        this.stock = stock;
    }

    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
