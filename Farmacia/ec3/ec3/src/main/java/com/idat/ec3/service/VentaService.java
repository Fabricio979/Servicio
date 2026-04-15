package com.idat.ec3.service;
import com.idat.ec3.model.Venta;
import java.util.List;
import java.util.Optional;

public interface VentaService {
    List<Venta> listarVentas();
    Optional<Venta> ventaPorID(Integer id);
    Venta addVenta(Venta venta);
    Optional<Venta> actVenta(Integer id, Venta venta);
    boolean remVenta(Integer id);
}