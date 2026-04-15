package com.idat.ec3.service;

import com.idat.ec3.model.Almacen;

import java.util.List;
import java.util.Optional;

public interface AlmacenService {
    List<Almacen> listarStock();
    Optional<Almacen> stockPorID(Integer id);
    Almacen addStock(Almacen almacen);
    Optional<Almacen> actStock(Integer id, Almacen almacen);
    boolean remStock(Integer id);
}
