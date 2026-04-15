package com.idat.ec3.service;
import com.idat.ec3.model.DetalleVenta;
import com.idat.ec3.repository.DetalleVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DetalleVentaServiceImpl implements DetalleVentaService {
    @Autowired private DetalleVentaRepository repo;
    @Override public List<DetalleVenta> listarDetalles() { return repo.findAll(); }
    @Override public Optional<DetalleVenta> detallePorID(Integer id) { return repo.findById(id); }
    @Override public DetalleVenta addDetalle(DetalleVenta d) { return repo.save(d); }
    @Override public Optional<DetalleVenta> actDetalle(Integer id, DetalleVenta d) {
        return repo.findById(id).map(e -> {
            e.setDescripcion(d.getDescripcion());
            e.setPrecioUnitario(d.getPrecioUnitario());
            e.setVenta(d.getVenta());
            return repo.save(e);
        });
    }
    @Override public boolean remDetalle(Integer id) {
        if (repo.existsById(id)) { repo.deleteById(id); return true; }
        return false;
    }
}