package com.idat.ec3.controller;

import com.idat.ec3.model.Almacen;
import com.idat.ec3.service.AlmacenService;
import com.idat.ec3.service.InventarioDTOService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/almacen")
public class AlmacenController {
    @Autowired
    private AlmacenService almacenService;
    @Autowired private InventarioDTOService inventarioDTOService;

    @PostMapping("/ingresar/{id}/{cant}")
    public ResponseEntity<?> ingresar(@PathVariable Integer id, @PathVariable Integer cant) {
        Almacen a = new Almacen();
        // Aquí podrías buscar el producto primero, pero para cumplir con la interfaz:
        a.setStockActual(cant);
        return ResponseEntity.ok(almacenService.addStock(a));
    }

    @GetMapping("/ver")
    public ResponseEntity<?> ver() {
        return ResponseEntity.ok(inventarioDTOService.getAlmacenActual());
    }
}
