package com.idat.ec3.service;

import com.idat.ec3.model.Movimiento;
import com.idat.ec3.repository.MovimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovimientoServiceImpl implements MovimientoService {
    @Autowired
    private MovimientoRepository movRepo;
    @Override public List<Movimiento> listarMovimientos() { return movRepo.findAll(); }
    @Override public Optional<Movimiento> movPorID(Integer id) { return movRepo.findById(id); }
    @Override public Movimiento addMov(Movimiento m) { return movRepo.save(m); }
    @Override public Optional<Movimiento> actMov(Integer id, Movimiento m) {
        return movRepo.findById(id).map(e -> { e.setCantidad(m.getCantidad()); return movRepo.save(e); });
    }
    @Override public boolean remMov(Integer id) {
        if(movRepo.existsById(id)) { movRepo.deleteById(id); return true; } return false;
    }
}
