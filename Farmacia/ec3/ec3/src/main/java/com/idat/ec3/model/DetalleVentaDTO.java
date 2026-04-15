package com.idat.ec3.model;
import lombok.Data;

@Data
public class DetalleVentaDTO {
    private Integer idDetalle;
    private String descripcion;
    private Double precioUnitario;
    private Integer idVenta;
    private String comprobanteVenta;
}