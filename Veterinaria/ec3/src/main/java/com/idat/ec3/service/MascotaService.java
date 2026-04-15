package com.idat.ec3.service;

import com.idat.ec3.model.Mascota;

import java.util.List;
import java.util.Optional;

public interface MascotaService {
    List<Mascota> listarMascotas();
    Optional<Mascota> mascotasPorID(Integer id);
    Mascota addMascota(Mascota mascota);
    Optional<Mascota> actMascota(Integer id, Mascota mascota);
    boolean remMascota(Integer id);
}
