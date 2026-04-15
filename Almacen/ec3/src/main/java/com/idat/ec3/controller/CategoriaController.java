package com.idat.ec3.controller;

import com.idat.ec3.model.Categoria;
import com.idat.ec3.service.CategoriaDTOService;
import com.idat.ec3.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    @Autowired
    private CategoriaService categoriaService;
    @Autowired private CategoriaDTOService categoriaDTOService;

    @PostMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody Categoria categoria) {
        // Cambiado de crearCategoria a addCategoria
        return ResponseEntity.ok(categoriaService.addCategoria(categoria));
    }

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(categoriaDTOService.getAllCategorias());
    }
}
