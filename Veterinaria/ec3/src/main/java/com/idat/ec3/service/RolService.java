package com.idat.ec3.service;

import com.idat.ec3.model.Rol;

import java.util.List;
import java.util.Optional;

public interface RolService {
    List<Rol> listarRoles();
    Optional<Rol> rolesPorID(Integer id);
    Rol addRol(Rol rol);
    Optional<Rol> actRol(Integer id, Rol rol);
    boolean remRol(Integer id);
}
