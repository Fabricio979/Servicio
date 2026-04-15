package com.idat.ec3.service;

import com.idat.ec3.model.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolServiceImpl implements RolService {
    @Autowired private com.idat.ec3.repository.RolRepository repo;
    @Override public List<Rol> listarRoles() { return repo.findAll(); }
    @Override public Optional<Rol> rolesPorID(Integer id) { return repo.findById(id); }
    @Override public Rol addRol(Rol r) { return repo.save(r); }
    @Override public Optional<Rol> actRol(Integer id, Rol r) {
        return repo.findById(id).map(e -> { e.setNombre(r.getNombre()); return repo.save(e); });
    }
    @Override public boolean remRol(Integer id) {
        if(repo.existsById(id)) { repo.deleteById(id); return true; }
        return false;
    }
}
