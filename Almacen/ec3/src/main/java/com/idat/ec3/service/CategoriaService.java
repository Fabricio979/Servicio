package com.idat.ec3.service;

import com.idat.ec3.model.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    List<Categoria> listarCategorias();
    Optional<Categoria> categoriaPorID(Integer id);
    Categoria addCategoria(Categoria categoria);
    Optional<Categoria> actCategoria(Integer id, Categoria categoria);
    boolean remCategoria(Integer id);
}
