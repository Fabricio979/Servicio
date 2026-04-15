package com.idat.ec3.service;

import com.idat.ec3.model.Rol;
import com.idat.ec3.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolServiceImpl implements RolService {
    @Autowired
    private RolRepository rolRepo;
    @Override public List<Rol> listarRoles() { return rolRepo.findAll(); }
    @Override public Optional<Rol> rolesPorID(Integer id) { return rolRepo.findById(id); }
    @Override public Rol addRol(Rol rol) { return rolRepo.save(rol); }
    @Override public Optional<Rol> actRol(Integer id, Rol rol) {
        return rolRepo.findById(id).map(e -> { e.setNombre(rol.getNombre()); return rolRepo.save(e); });
    }
    @Override public boolean remRol(Integer id) {
        if(rolRepo.existsById(id)) { rolRepo.deleteById(id); return true; } return false;
    }
}
