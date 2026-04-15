package com.idat.ec3.controller;

import com.idat.ec3.model.Tratamiento;
import com.idat.ec3.model.TratamientoDTO;
import com.idat.ec3.service.TratamientoDTOService;
import com.idat.ec3.service.TratamientoServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tratamientos")
public class TratamientoContoller {
    @Autowired private TratamientoServiceImpl servicioTratamientos;
    @Autowired private TratamientoDTOService tratamientoDTOService;

    @GetMapping("/allDTO") public List<TratamientoDTO> getAllTratamientosDTO() { return tratamientoDTOService.getAllTratamientos(); }
    @GetMapping("/all") public List<Tratamiento> getAllTratamientos() { return servicioTratamientos.listarTratamientos(); }
    @GetMapping("/{id}") public ResponseEntity<Tratamiento> getTratamientoById(@PathVariable Integer id) {
        return servicioTratamientos.tratamientosPorID(id).map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @GetMapping("/{id}/presupuesto/{idMedicamento}")
    public ResponseEntity<String> getPresupuesto(@PathVariable Integer id, @PathVariable Integer idMedicamento) {
        try {
            Double total = servicioTratamientos.calcularPresupuesto(id, idMedicamento);
            return ResponseEntity.ok("El costo total (Tratamiento + Medicamento) es: S/ " + total);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    @PostMapping("/create") public ResponseEntity<Tratamiento> createTratamiento(@RequestBody Tratamiento tratamiento) {
        return new ResponseEntity<>(servicioTratamientos.addTratamiento(tratamiento), HttpStatus.CREATED);
    }
    @PutMapping("/{id}") public ResponseEntity<Tratamiento> updateTratamiento(@PathVariable Integer id, @RequestBody Tratamiento tratamiento) {
        return servicioTratamientos.actTratamiento(id, tratamiento).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}") public ResponseEntity<String> deleteTratamiento(@PathVariable Integer id) {
        return servicioTratamientos.remTratamiento(id) ? ResponseEntity.ok("Tratamiento eliminado con éxito.") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("No encontrado.");
    }
}
