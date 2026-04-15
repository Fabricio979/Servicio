package com.idat.ec3.service;

import com.idat.ec3.model.InventarioDTO;
import com.idat.ec3.model.Mostrador;
import com.idat.ec3.repository.MostradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MostradorDTOService {
    @Autowired
    private MostradorRepository mosRepo;

    public List<InventarioDTO> getMostradorActual() {
        return mosRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private InventarioDTO mapToDTO(Mostrador m) {
        InventarioDTO dto = new InventarioDTO();
        dto.setNombreProducto(m.getProducto().getNombre());
        dto.setStock(m.getStockVenta());
        return dto;
    }
}
