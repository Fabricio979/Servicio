package com.idat.ec3.service;

import com.idat.ec3.model.Rol;
import com.idat.ec3.model.Usuario;
import com.idat.ec3.model.UsuarioDTO;
import com.idat.ec3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioDTOService {
    @Autowired
    private UsuarioRepository usuarioRepo;

    public List<UsuarioDTO> getAllUsuarios() {
        return usuarioRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private UsuarioDTO mapToDTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setUsername(usuario.getUsuario());
        dto.setEnabled(usuario.getActivo());

        if (usuario.getRoles() != null) {
            List<String> nombresRoles = usuario.getRoles().stream()
                    .map(Rol::getNombre)
                    .collect(Collectors.toList());
            dto.setRoles(nombresRoles);
        }
        return dto;
    }
}
