package com.idat.ec3.service;

import com.idat.ec3.model.Mostrador;

import java.util.List;
import java.util.Optional;

public interface MostradorService {
    List<Mostrador> listarMostrador();
    Optional<Mostrador> mostradorPorID(Integer id);
    Mostrador addMostrador(Mostrador mostrador);
    Optional<Mostrador> actMostrador(Integer id, Mostrador mostrador);
    boolean remMostrador(Integer id);
}
