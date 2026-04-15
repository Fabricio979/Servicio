package com.idat.ec3.controller;

import com.idat.ec3.model.DetalleVenta;
import com.idat.ec3.model.DetalleVentaDTO;
import com.idat.ec3.service.DetalleVentaDTOService;
import com.idat.ec3.service.DetalleVentaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/detalles-venta")
public class DetalleVentaController {

    @Autowired
    private DetalleVentaServiceImpl servicioDetalles;

    @Autowired
    private DetalleVentaDTOService detalleDTOService;

    @GetMapping("/allDTO")
    public List<DetalleVentaDTO> getAllDetallesDTO() {
        return detalleDTOService.getAllDetalles();
    }

    @PostMapping("/create")
    public ResponseEntity<DetalleVenta> createDetalle(@RequestBody DetalleVenta detalle) {
        return new ResponseEntity<>(servicioDetalles.addDetalle(detalle), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDetalle(@PathVariable Integer id) {
        return servicioDetalles.remDetalle(id) ?
                ResponseEntity.ok("Detalle eliminado.") :
                ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}