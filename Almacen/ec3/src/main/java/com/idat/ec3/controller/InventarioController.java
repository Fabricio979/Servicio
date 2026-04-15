package com.idat.ec3.controller;


import com.idat.ec3.repository.MovimientoRepository;
import com.idat.ec3.service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    @Autowired private InventarioService inventarioService;
    @Autowired private MovimientoRepository movimientoRepo;

    @PostMapping("/almacen/ingresar/{idProducto}/{cantidad}")
    public ResponseEntity<?> ingresar(@PathVariable Integer idProducto, @PathVariable Integer cantidad) {
        try {
            inventarioService.ingresarAlmacen(idProducto, cantidad);
            return ResponseEntity.ok("Stock ingresado al Almacén");
        } catch(Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/mostrador/abastecer/{idProducto}/{cantidad}")
    public ResponseEntity<?> abastecer(@PathVariable Integer idProducto, @PathVariable Integer cantidad) {
        try {
            inventarioService.trasladarAMostrador(idProducto, cantidad);
            return ResponseEntity.ok("Mostrador abastecido");
        } catch(Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/auditoria")
    public ResponseEntity<?> verAuditoria() {
        return ResponseEntity.ok(movimientoRepo.findAll());
    }

    @PostMapping("/reponer/{idProducto}/{cantidad}")
    public ResponseEntity<String> reponerStock(@PathVariable Integer idProducto, @PathVariable Integer cantidad) {
        try {
            // Reutilizamos tu lógica impecable de traslado
            inventarioService.trasladarAMostrador(idProducto, cantidad);
            return ResponseEntity.ok("Almacén: Se enviaron " + cantidad + " unidades a la Farmacia por solicitud automática.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Almacén Error: " + e.getMessage());
        }
    }
}
