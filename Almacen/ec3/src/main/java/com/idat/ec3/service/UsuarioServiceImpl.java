package com.idat.ec3.service;

import com.idat.ec3.model.Usuario;
import com.idat.ec3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioRepository userRepo;
    @Override public List<Usuario> listarUsuarios() { return userRepo.findAll(); }
    @Override public Optional<Usuario> usuarioPorID(Integer id) { return userRepo.findById(id); }
    @Override public Usuario addUsuario(Usuario u) { return userRepo.save(u); }
    @Override public Optional<Usuario> actUsuario(Integer id, Usuario u) {
        return userRepo.findById(id).map(e -> { e.setUsuario(u.getUsuario()); e.setActivo(u.getActivo()); return userRepo.save(e); });
    }
    @Override public boolean remUsuario(Integer id) {
        if(userRepo.existsById(id)) { userRepo.deleteById(id); return true; } return false;
    }
}
