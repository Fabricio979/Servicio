package com.idat.ec3.controller;

import com.idat.ec3.model.Producto;
import com.idat.ec3.service.ProductoDTOService;
import com.idat.ec3.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    @Autowired
    private ProductoService productoService;
    @Autowired private ProductoDTOService productoDTOService;

    @PostMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody Producto producto) {
        // Cambiado de crearProducto a addProducto
        return ResponseEntity.ok(productoService.addProducto(producto));
    }

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(productoDTOService.getAllProductos());
    }
}
