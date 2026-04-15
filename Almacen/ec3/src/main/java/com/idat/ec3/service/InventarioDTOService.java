package com.idat.ec3.service;

import com.idat.ec3.model.InventarioDTO;
import com.idat.ec3.repository.AlmacenRepository;
import com.idat.ec3.repository.MostradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventarioDTOService {

    @Autowired private AlmacenRepository alRepo;
    @Autowired private MostradorRepository mosRepo;

    // Mapeo para el Almacén Principal
    public List<InventarioDTO> getAlmacenActual() {
        return alRepo.findAll().stream().map(a -> {
            InventarioDTO dto = new InventarioDTO();
            dto.setNombreProducto(a.getProducto().getNombre()); // Sacamos el nombre desde el Producto
            dto.setStock(a.getStockActual()); // Usamos stockActual de la entidad Almacen
            return dto;
        }).collect(Collectors.toList());
    }

    // Mapeo para el Mostrador / Farmacia
    public List<InventarioDTO> getMostradorActual() {
        return mosRepo.findAll().stream().map(m -> {
            InventarioDTO dto = new InventarioDTO();
            dto.setNombreProducto(m.getProducto().getNombre());
            dto.setStock(m.getStockVenta()); // Usamos stockVenta de la entidad Mostrador
            return dto;
        }).collect(Collectors.toList());
    }
}
