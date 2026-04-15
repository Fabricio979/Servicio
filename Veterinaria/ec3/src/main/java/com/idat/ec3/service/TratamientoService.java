package com.idat.ec3.service;

import com.idat.ec3.model.Tratamiento;

import java.util.List;
import java.util.Optional;

public interface TratamientoService {
    List<Tratamiento> listarTratamientos();
    Optional<Tratamiento> tratamientosPorID(Integer id);
    Tratamiento addTratamiento(Tratamiento tratamiento);
    Optional<Tratamiento> actTratamiento(Integer id, Tratamiento tratamiento);
    boolean remTratamiento(Integer id);
    Double calcularPresupuesto(Integer idTratamiento, Integer idMedicamento);
}

