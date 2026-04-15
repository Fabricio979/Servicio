package com.idat.ec3.service;
import com.idat.ec3.model.DetalleVenta;
import java.util.List;
import java.util.Optional;

public interface DetalleVentaService {
    List<DetalleVenta> listarDetalles();
    Optional<DetalleVenta> detallePorID(Integer id);
    DetalleVenta addDetalle(DetalleVenta detalle);
    Optional<DetalleVenta> actDetalle(Integer id, DetalleVenta detalle);
    boolean remDetalle(Integer id);
}