package com.idat.ec3.service;

import com.idat.ec3.model.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listarProductos();
    Optional<Producto> productoPorID(Integer id);
    Producto addProducto(Producto producto);
    Optional<Producto> actProducto(Integer id, Producto producto);
    boolean remProducto(Integer id);
}
