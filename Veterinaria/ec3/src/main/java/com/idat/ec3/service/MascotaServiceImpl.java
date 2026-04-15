package com.idat.ec3.service;

import com.idat.ec3.model.Mascota;
import com.idat.ec3.repository.MascotaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaServiceImpl implements MascotaService{
    @Autowired
    private MascotaRepository mascotaRepo;
    @Override
    @Transactional
    public List<Mascota> listarMascotas() {
        return mascotaRepo.findAll(); }
    @Override
    public Optional<Mascota> mascotasPorID(Integer id) {
        return mascotaRepo.findById(id); }
    @Override
    public Mascota addMascota(Mascota mascota) {
        return mascotaRepo.save(mascota); }
    @Override
    public Optional<Mascota> actMascota(Integer id, Mascota mascota) {
        return mascotaRepo.findById(id).map(existing -> {
            existing.setNombre(mascota.getNombre());
            existing.setEspecie(mascota.getEspecie());
            existing.setCliente(mascota.getCliente());
            return mascotaRepo.save(existing);
        });
    }
    @Override
    public boolean remMascota(Integer id) {
        if (mascotaRepo.existsById(id)) {
            mascotaRepo.deleteById(id); return true; }
        return false;
    }
}
