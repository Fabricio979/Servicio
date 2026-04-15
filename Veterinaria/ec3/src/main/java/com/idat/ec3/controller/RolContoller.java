package com.idat.ec3.controller;

import com.idat.ec3.model.Rol;
import com.idat.ec3.model.RolDTO;
import com.idat.ec3.service.RolDTOService;
import com.idat.ec3.service.RolServiceImpl;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RolContoller {
    @Autowired
    private RolServiceImpl servicioRoles;
    @Autowired
    private RolDTOService rolDTOService;

    @GetMapping("/allDTO")
    public List<RolDTO> getAllRolesDTO() {
        return rolDTOService.getAllRoles(); }
    @GetMapping("/all")
    public List<Rol> getAllRoles() {
        return servicioRoles.listarRoles(); }
    @GetMapping("/{id}")
    public ResponseEntity<Rol> getRolById(@PathVariable Integer id) {
        return servicioRoles.rolesPorID(id).map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/create") public ResponseEntity<Rol> createRol(@RequestBody Rol rol) {
        return new ResponseEntity<>(servicioRoles.addRol(rol), HttpStatus.CREATED);
    }
    @PutMapping("/{id}") public ResponseEntity<Rol> updateRol(@PathVariable Integer id, @RequestBody Rol rol) {
        return servicioRoles.actRol(id, rol).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}") public ResponseEntity<String> deleteRol(@PathVariable Integer id) {
        return servicioRoles.remRol(id) ? ResponseEntity.ok("Rol eliminado con éxito.") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("No encontrado.");
    }
}
