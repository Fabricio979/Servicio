package com.idat.ec3.service;

import com.idat.ec3.model.Cita;

import java.util.List;
import java.util.Optional;

public interface CitaService {
    List<Cita> listarCitas();
    Optional<Cita> citasPorID(Integer id);
    Cita addCita(Cita cita);
    Optional<Cita> actCita(Integer id, Cita cita);
    boolean remCita(Integer id);
}
