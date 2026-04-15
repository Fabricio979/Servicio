package com.idat.ec3.controller;

import com.idat.ec3.model.Mascota;
import com.idat.ec3.model.MascotaDTO;
import com.idat.ec3.service.MascotaDTOService;
import com.idat.ec3.service.MascotaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mascotas")
public class MascotaContoller {
    @Autowired
    private MascotaServiceImpl servicioMascotas;
    @Autowired
    private MascotaDTOService mascotaDTOService;

    @GetMapping("/allDTO")
    public List<MascotaDTO> getAllMascotasDTO() {
        return mascotaDTOService.getAllMascotas(); }
    @GetMapping("/all")
    public List<Mascota> getAllMascotas() {
        return servicioMascotas.listarMascotas(); }
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> getMascotaById(@PathVariable Integer id) {
        return servicioMascotas.mascotasPorID(id).map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/create")
    public ResponseEntity<Mascota> createMascota(@RequestBody Mascota mascota) {
        return new ResponseEntity<>(servicioMascotas.addMascota(mascota), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Mascota> updateMascota(@PathVariable Integer id, @RequestBody Mascota mascota) {
        return servicioMascotas.actMascota(id, mascota).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMascota(@PathVariable Integer id) {
        return servicioMascotas.remMascota(id) ? ResponseEntity.ok("Mascota eliminada con éxito.") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("No encontrado.");
    }
}
