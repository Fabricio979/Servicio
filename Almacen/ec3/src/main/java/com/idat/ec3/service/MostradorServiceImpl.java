package com.idat.ec3.service;

import com.idat.ec3.model.Mostrador;
import com.idat.ec3.repository.MostradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MostradorServiceImpl implements MostradorService {
    @Autowired
    private MostradorRepository mosRepo;
    @Override public List<Mostrador> listarMostrador() { return mosRepo.findAll(); }
    @Override public Optional<Mostrador> mostradorPorID(Integer id) { return mosRepo.findById(id); }
    @Override public Mostrador addMostrador(Mostrador m) { return mosRepo.save(m); }
    @Override public Optional<Mostrador> actMostrador(Integer id, Mostrador m) {
        return mosRepo.findById(id).map(e -> { e.setStockVenta(m.getStockVenta()); return mosRepo.save(e); });
    }
    @Override public boolean remMostrador(Integer id) {
        if(mosRepo.existsById(id)) { mosRepo.deleteById(id); return true; } return false;
    }
}
