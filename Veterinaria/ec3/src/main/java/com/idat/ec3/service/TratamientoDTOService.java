package com.idat.ec3.service;

import com.idat.ec3.model.Tratamiento;
import com.idat.ec3.model.TratamientoDTO;
import com.idat.ec3.repository.TratamientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TratamientoDTOService {
    @Autowired
    private TratamientoRepository tratamientoRepo;
    public List<TratamientoDTO> getAllTratamientos() {
        return tratamientoRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    private TratamientoDTO mapToDTO(Tratamiento tratamiento) {
        TratamientoDTO dto = new TratamientoDTO();
        dto.setIdTratamiento(tratamiento.getIdTratamiento());
        dto.setDescripcion(tratamiento.getDescripcion());
        dto.setCosto(tratamiento.getCosto());
        if (tratamiento.getCita() != null) {
            dto.setIdCita(tratamiento.getCita().getIdCita());
            dto.setMotivoCita(tratamiento.getCita().getMotivo());
        }
        return dto;
    }
}
