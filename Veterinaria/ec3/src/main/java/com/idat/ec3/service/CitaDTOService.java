package com.idat.ec3.service;

import com.idat.ec3.model.CItaDTO;
import com.idat.ec3.model.Cita;
import com.idat.ec3.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CitaDTOService {
    @Autowired
    private CitaRepository citaRepo;
    public List<CItaDTO> getAllCitas() {
        return citaRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    private CItaDTO mapToDTO(Cita cita) {
        CItaDTO dto = new CItaDTO();
        dto.setIdCita(cita.getIdCita());
        dto.setFecha(cita.getFecha());
        dto.setMotivo(cita.getMotivo());
        if (cita.getMascota() != null) {
            dto.setIdMascota(cita.getMascota().getIdMascota());
            dto.setNombreMascota(cita.getMascota().getNombre());
        }
        return dto;
    }
}
