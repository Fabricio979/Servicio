package com.idat.ec3.controller;

import com.idat.ec3.model.Rol;
import com.idat.ec3.model.RolDTO;
import com.idat.ec3.service.RolDTOService;
import com.idat.ec3.service.RolServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RolController {

    @Autowired
    private RolServiceImpl servicioRoles;

    @Autowired
    private RolDTOService rolDTOService;

    @GetMapping("/allDTO")
    public List<RolDTO> getAllRolesDTO() {
        return rolDTOService.getAllRoles();
    }

    @PostMapping("/create")
    public ResponseEntity<Rol> createRol(@RequestBody Rol rol) {
        return new ResponseEntity<>(servicioRoles.addRol(rol), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRol(@PathVariable Integer id) {
        return servicioRoles.remRol(id) ?
                ResponseEntity.ok("Rol eliminado.") :
                ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}