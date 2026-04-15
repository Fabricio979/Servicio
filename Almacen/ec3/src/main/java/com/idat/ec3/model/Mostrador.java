package com.idat.ec3.model;

import jakarta.persistence.*;

@Entity
@Table(name="mostrador")
public class Mostrador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMostrador;

    @OneToOne
    @JoinColumn(name="producto_id")
    private Producto producto;
    private Integer stockVenta;

    public Mostrador() {}

    public Integer getIdMostrador() { return idMostrador; }
    public void setIdMostrador(Integer idMostrador) { this.idMostrador = idMostrador; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Integer getStockVenta() { return stockVenta; }
    public void setStockVenta(Integer stockVenta) { this.stockVenta = stockVenta; }
}
