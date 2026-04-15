package com.idat.ec3.controller;

import com.idat.ec3.model.Medicamento;
import com.idat.ec3.model.MedicamentoDTO;
import com.idat.ec3.service.MedicamentoDTOService;
import com.idat.ec3.service.MedicamentoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicamentos")
public class MedicamentoController {

    @Autowired
    private MedicamentoServiceImpl servicioMedicamentos;

    @Autowired
    private MedicamentoDTOService medicamentoDTOService;

    @GetMapping("/allDTO")
    public List<MedicamentoDTO> getAllMedicamentosDTO() {
        return medicamentoDTOService.getAllMedicamentos();
    }

    @GetMapping("/all")
    public List<Medicamento> getAllMedicamentos() {
        return servicioMedicamentos.listarMedicamentos();
    }

    @PostMapping("/create")
    public ResponseEntity<Medicamento> createMedicamento(@RequestBody Medicamento medicamento) {
        return new ResponseEntity<>(servicioMedicamentos.addMedicamento(medicamento), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medicamento> updateMedicamento(@PathVariable Integer id, @RequestBody Medicamento medicamento) {
        return servicioMedicamentos.actMedicamento(id, medicamento)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMedicamento(@PathVariable Integer id) {
        return servicioMedicamentos.remMedicamento(id) ?
                ResponseEntity.ok("Medicamento eliminado.") :
                ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}