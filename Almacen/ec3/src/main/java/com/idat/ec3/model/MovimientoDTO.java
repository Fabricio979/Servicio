package com.idat.ec3.model;

import java.time.LocalDateTime;

public class MovimientoDTO {
    private String producto;
    private String tipoMovimiento;
    private Integer cantidad;
    private LocalDateTime fecha;
    private String usuarioResponsable;

    public MovimientoDTO() {}
    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }
    public String getTipoMovimiento() { return tipoMovimiento; }
    public void setTipoMovimiento(String tipoMovimiento) { this.tipoMovimiento = tipoMovimiento; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getUsuarioResponsable() { return usuarioResponsable; }
    public void setUsuarioResponsable(String usuarioResponsable) { this.usuarioResponsable = usuarioResponsable; }
}
