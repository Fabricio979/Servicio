package com.idat.ec3.service;

import com.idat.ec3.model.Movimiento;

import java.util.List;
import java.util.Optional;

public interface MovimientoService {
    List<Movimiento> listarMovimientos();
    Optional<Movimiento> movPorID(Integer id);
    Movimiento addMov(Movimiento mov);
    Optional<Movimiento> actMov(Integer id, Movimiento mov);
    boolean remMov(Integer id);
}