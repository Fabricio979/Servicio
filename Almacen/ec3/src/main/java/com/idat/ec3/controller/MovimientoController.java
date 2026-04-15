package com.idat.ec3.controller;

import com.idat.ec3.service.MovimientoDTOService;
import com.idat.ec3.service.MovimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {
    @Autowired
    private MovimientoService movimientoService;
    @Autowired private MovimientoDTOService movimientoDTOService;

    @GetMapping("/auditoria")
    public ResponseEntity<?> verAuditoria() {
        // Cambiado de obtenerAuditoria a getAllMovimientos
        return ResponseEntity.ok(movimientoDTOService.getAllMovimientos());
    }
}
