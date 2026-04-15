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
        return rolRepo.findAll().stream().map(r -> new RolDTO(r.getId(), r.getNombre())).collect(Collectors.toList());
    }
}
