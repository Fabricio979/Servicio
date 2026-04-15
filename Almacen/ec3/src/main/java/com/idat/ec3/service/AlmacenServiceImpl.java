package com.idat.ec3.service;

import com.idat.ec3.model.Almacen;
import com.idat.ec3.repository.AlmacenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlmacenServiceImpl implements AlmacenService {
    @Autowired
    private AlmacenRepository alRepo;
    @Override public List<Almacen> listarStock() { return alRepo.findAll(); }
    @Override public Optional<Almacen> stockPorID(Integer id) { return alRepo.findById(id); }
    @Override public Almacen addStock(Almacen a) { return alRepo.save(a); }
    @Override public Optional<Almacen> actStock(Integer id, Almacen a) {
        return alRepo.findById(id).map(e -> { e.setStockActual(a.getStockActual()); return alRepo.save(e); });
    }
    @Override public boolean remStock(Integer id) {
        if(alRepo.existsById(id)) { alRepo.deleteById(id); return true; } return false;
    }
}
