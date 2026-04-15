package com.idat.ec3.service;

import com.idat.ec3.model.Mascota;
import com.idat.ec3.model.MascotaDTO;
import com.idat.ec3.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MascotaDTOService {
    @Autowired
    private MascotaRepository mascotaRepo;
    public List<MascotaDTO> getAllMascotas() {
        return mascotaRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    private MascotaDTO mapToDTO(Mascota mascota) {
        MascotaDTO dto = new MascotaDTO();
        dto.setIdMascota(mascota.getIdMascota());
        dto.setNombre(mascota.getNombre());
        dto.setEspecie(mascota.getEspecie());
        if (mascota.getCliente() != null) {
            dto.setIdCliente(mascota.getCliente().getIdCliente());
            dto.setNombreCliente(mascota.getCliente().getNombre());
        }
        return dto;
    }
}
