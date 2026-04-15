package com.idat.ec3.service;
import com.idat.ec3.model.Venta;
import com.idat.ec3.model.VentaDTO;
import com.idat.ec3.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VentaDTOService {
    @Autowired private VentaRepository repo;
    public List<VentaDTO> getAllVentas() {
        return repo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    private VentaDTO mapToDTO(Venta v) {
        VentaDTO d = new VentaDTO();
        d.setIdVenta(v.getIdVenta());
        d.setFecha(v.getFecha());
        d.setComprobante(v.getComprobante());
        if(v.getMedicamento() != null) {
            d.setIdMedicamento(v.getMedicamento().getIdMedicamento());
            d.setNombreMedicamento(v.getMedicamento().getNombre());
        }
        return d;
    }
}