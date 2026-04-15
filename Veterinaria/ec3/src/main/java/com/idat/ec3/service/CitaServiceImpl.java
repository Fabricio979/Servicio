package com.idat.ec3.service;

import com.idat.ec3.model.Cita;
import com.idat.ec3.repository.CitaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImpl implements CitaService{
    @Autowired
    private CitaRepository citaRepo;
    @Override
    @Transactional
    public List<Cita> listarCitas() {
        return citaRepo.findAll(); }
    @Override
    public Optional<Cita> citasPorID(Integer id) {
        return citaRepo.findById(id); }
    @Override
    public Cita addCita(Cita cita) {
        return citaRepo.save(cita); }
    @Override
    public Optional<Cita> actCita(Integer id, Cita cita) {
        return citaRepo.findById(id).map(existing -> {
            existing.setFecha(cita.getFecha());
            existing.setMotivo(cita.getMotivo());
            existing.setMascota(cita.getMascota());
            return citaRepo.save(existing);
        });
    }
    @Override public boolean remCita(Integer id) {
        if (citaRepo.existsById(id)) {
            citaRepo.deleteById(id); return true; }
        return false;
    }
}
