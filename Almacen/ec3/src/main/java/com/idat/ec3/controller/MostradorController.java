package com.idat.ec3.controller;

import com.idat.ec3.model.Mostrador;
import com.idat.ec3.service.InventarioDTOService;
import com.idat.ec3.service.MostradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mostrador")
public class MostradorController {
    @Autowired
    private MostradorService mostradorService;
    @Autowired private InventarioDTOService inventarioDTOService;

    @PostMapping("/abastecer")
    public ResponseEntity<?> abastecer(@RequestBody Mostrador mostrador) {
        // Cambiado de abastecerMostrador a addMostrador
        return ResponseEntity.ok(mostradorService.addMostrador(mostrador));
    }

    @GetMapping("/ver")
    public ResponseEntity<?> ver() {
        return ResponseEntity.ok(inventarioDTOService.getMostradorActual());
    }
}
