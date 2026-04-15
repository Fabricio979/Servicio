package com.idat.ec3.service;
import com.idat.ec3.model.DetalleVenta;
import com.idat.ec3.model.DetalleVentaDTO;
import com.idat.ec3.repository.DetalleVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DetalleVentaDTOService {
    @Autowired private DetalleVentaRepository repo;
    public List<DetalleVentaDTO> getAllDetalles() {
        return repo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    private DetalleVentaDTO mapToDTO(DetalleVenta e) {
        DetalleVentaDTO d = new DetalleVentaDTO();
        d.setIdDetalle(e.getIdDetalle());
        d.setDescripcion(e.getDescripcion());
        d.setPrecioUnitario(e.getPrecioUnitario());
        if(e.getVenta() != null) {
            d.setIdVenta(e.getVenta().getIdVenta());
            d.setComprobanteVenta(e.getVenta().getComprobante());
        }
        return d;
    }
}