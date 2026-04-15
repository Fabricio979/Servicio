package com.idat.ec3.service;

import com.idat.ec3.model.Rol;
import com.idat.ec3.model.RolDTO;
import com.idat.ec3.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RolDTOService {
    @Autowired
    private RolRepository rolRepo;

    public List<RolDTO> getAllRoles() {
        return rolRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private RolDTO mapToDTO(Rol rol) {
        RolDTO dto = new RolDTO();
        dto.setId(rol.getId());
        dto.setNombre(rol.getNombre());
        return dto;
    }
}
