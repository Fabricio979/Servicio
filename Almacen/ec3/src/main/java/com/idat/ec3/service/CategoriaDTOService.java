package com.idat.ec3.service;

import com.idat.ec3.model.Categoria;
import com.idat.ec3.model.CategoriaDTO;
import com.idat.ec3.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaDTOService {

    @Autowired
    private CategoriaRepository categoriaRepo;

    public List<CategoriaDTO> getAllCategorias() {
        return categoriaRepo.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private CategoriaDTO mapToDTO(Categoria categoria) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setIdCategoria(categoria.getIdCategoria());
        dto.setNombre(categoria.getNombre());
        return dto;
    }
}