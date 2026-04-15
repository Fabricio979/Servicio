package com.idat.ec3.service;

import com.idat.ec3.model.Producto;
import com.idat.ec3.model.ProductoDTO;
import com.idat.ec3.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoDTOService {

    @Autowired
    private ProductoRepository productoRepo;

    public List<ProductoDTO> getAllProductos() {
        return productoRepo.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private ProductoDTO mapToDTO(Producto producto) {
        ProductoDTO dto = new ProductoDTO();
        dto.setIdProducto(producto.getIdProducto());
        dto.setNombre(producto.getNombre());
        dto.setPrecio(producto.getPrecio());

        // Aplanamos la categoría para que el JSON quede limpio
        if(producto.getCategoria() != null) {
            dto.setNombreCategoria(producto.getCategoria().getNombre());
        }
        return dto;
    }
}