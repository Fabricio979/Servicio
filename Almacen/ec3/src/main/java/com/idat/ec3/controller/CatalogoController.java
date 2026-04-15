package com.idat.ec3.controller;

import com.idat.ec3.model.Categoria;
import com.idat.ec3.model.Producto;
import com.idat.ec3.repository.CategoriaRepository;
import com.idat.ec3.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/catalogo")
public class CatalogoController {

    @Autowired private CategoriaRepository categoriaRepo;
    @Autowired private ProductoRepository productoRepo;

    @PostMapping("/categorias/crear")
    public ResponseEntity<?> crearCategoria(@RequestBody Categoria categoria) {
        categoriaRepo.save(categoria);
        return ResponseEntity.ok("Categoría creada");
    }

    @PostMapping("/productos/crear")
    public ResponseEntity<?> crearProducto(@RequestBody Producto producto) {
        productoRepo.save(producto);
        return ResponseEntity.ok("Producto creado");
    }
}
