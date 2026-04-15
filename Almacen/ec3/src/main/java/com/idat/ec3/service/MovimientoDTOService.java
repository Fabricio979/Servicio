package com.idat.ec3.service;

import com.idat.ec3.model.Movimiento;
import com.idat.ec3.model.MovimientoDTO;
import com.idat.ec3.repository.MovimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovimientoDTOService {
    @Autowired
    private MovimientoRepository movRepo;

    public List<MovimientoDTO> getAllMovimientos() {
        return movRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private MovimientoDTO mapToDTO(Movimiento m) {
        MovimientoDTO dto = new MovimientoDTO();
        dto.setProducto(m.getProducto().getNombre());
        dto.setTipoMovimiento(m.getTipoMovimiento());
        dto.setCantidad(m.getCantidad());
        dto.setFecha(m.getFecha());
        dto.setUsuarioResponsable(m.getUsuarioResponsable());
        return dto;
    }
}
