package com.idat.ec3.service;

import com.idat.ec3.model.RolDTO;
import com.idat.ec3.model.UsuarioDTO;
import com.idat.ec3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioDTOService {
    @Autowired
    private UsuarioRepository userRepo;
    public List<UsuarioDTO> getAllUsuarios() {
        return userRepo.findAll().stream().map(u -> {
            List<RolDTO> rolesDto = u.getRoles().stream().map(r -> new RolDTO(r.getId(), r.getNombre())).toList();
            return new UsuarioDTO(u.getId(), u.getUsuario(), u.getActivo(), rolesDto);
        }).collect(Collectors.toList());
    }
}
