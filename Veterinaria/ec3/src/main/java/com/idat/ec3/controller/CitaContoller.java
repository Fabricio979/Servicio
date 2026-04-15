package com.idat.ec3.controller;

import com.idat.ec3.model.CItaDTO;
import com.idat.ec3.model.Cita;
import com.idat.ec3.service.CitaDTOService;
import com.idat.ec3.service.CitaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaContoller {
    @Autowired
    private CitaServiceImpl servicioCitas;
    @Autowired private CitaDTOService citaDTOService;

    @GetMapping("/allDTO") public List<CItaDTO> getAllCitasDTO() { return citaDTOService.getAllCitas(); }
    @GetMapping("/all") public List<Cita> getAllCitas() { return servicioCitas.listarCitas(); }
    @GetMapping("/{id}") public ResponseEntity<Cita> getCitaById(@PathVariable Integer id) {
        return servicioCitas.citasPorID(id).map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/create") public ResponseEntity<Cita> createCita(@RequestBody Cita cita) {
        return new ResponseEntity<>(servicioCitas.addCita(cita), HttpStatus.CREATED);
    }
    @PutMapping("/{id}") public ResponseEntity<Cita> updateCita(@PathVariable Integer id, @RequestBody Cita cita) {
        return servicioCitas.actCita(id, cita).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}") public ResponseEntity<String> deleteCita(@PathVariable Integer id) {
        return servicioCitas.remCita(id) ? ResponseEntity.ok("Cita eliminada con éxito.") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("No encontrado.");
    }
}
