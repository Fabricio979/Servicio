package com.idat.ec3.service;

import com.idat.ec3.model.Categoria;
import com.idat.ec3.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepo;

    @Override
    @Transactional(readOnly = true)
    public List<Categoria> listarCategorias() {
        return categoriaRepo.findAll();
    }

    @Override
    public Optional<Categoria> categoriaPorID(Integer id) {
        return categoriaRepo.findById(id);
    }

    @Override
    public Categoria addCategoria(Categoria categoria) {
        return categoriaRepo.save(categoria);
    }

    @Override
    public Optional<Categoria> actCategoria(Integer id, Categoria categoria) {
        return categoriaRepo.findById(id).map(existing -> {
            existing.setNombre(categoria.getNombre());
            return categoriaRepo.save(existing);
        });
    }

    @Override
    public boolean remCategoria(Integer id) {
        if (categoriaRepo.existsById(id)) {
            categoriaRepo.deleteById(id);
            return true;
        }
        return false;
    }
}