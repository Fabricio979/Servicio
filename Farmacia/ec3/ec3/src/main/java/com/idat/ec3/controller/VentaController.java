package com.idat.ec3.controller;

import com.idat.ec3.model.Medicamento;
import com.idat.ec3.model.Venta;
import com.idat.ec3.model.VentaDTO;
import com.idat.ec3.service.MedicamentoService;
import com.idat.ec3.service.VentaDTOService;
import com.idat.ec3.service.VentaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    @Autowired
    private VentaServiceImpl servicioVentas;

    @Autowired
    private VentaDTOService ventaDTOService;

    @Autowired
    private MedicamentoService medicamentoService;

    @GetMapping("/allDTO")
    public List<VentaDTO> getAllVentasDTO() {
        return ventaDTOService.getAllVentas();
    }

    @GetMapping("/all")
    public List<Venta> getAllVentas() {
        return servicioVentas.listarVentas();
    }

    @PostMapping("/registrar")
    public ResponseEntity<Venta> registrarVenta(@RequestBody Venta venta) {
        return new ResponseEntity<>(servicioVentas.addVenta(venta), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Venta> updateVenta(@PathVariable Integer id, @RequestBody Venta venta) {
        return servicioVentas.actVenta(id, venta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVenta(@PathVariable Integer id) {
        return servicioVentas.remVenta(id) ?
                ResponseEntity.ok("Venta eliminada.") :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("No encontrada.");
    }

    @PostMapping("/receta-externa/{idMedicamento}")
    public ResponseEntity<?> registrarVentaDesdeVeterinaria(@PathVariable Integer idMedicamento) {
        try {
            Medicamento med = medicamentoService.medicamentoPorID(idMedicamento)
                    .orElseThrow(() -> new RuntimeException("El medicamento recetado no existe en la farmacia."));
            Venta nuevaVenta = new Venta();
            nuevaVenta.setComprobante("RECETA-VETERINARIA");
            nuevaVenta.setMedicamento(med);
            nuevaVenta.setFecha(LocalDate.now());
            Venta ventaGuardada = servicioVentas.addVenta(nuevaVenta);

            return ResponseEntity.ok(ventaGuardada);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error en Farmacia: " + e.getMessage());
        }
    }
}