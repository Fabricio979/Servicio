package com.idat.ec3.controller;

import com.idat.ec3.model.Usuario;
import com.idat.ec3.model.UsuarioDTO;
import com.idat.ec3.service.UsuarioDTOService;
import com.idat.ec3.service.UsuarioServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioServiceImpl servicioUsuarios;

    @Autowired
    private UsuarioDTOService usuarioDTOService;

    @GetMapping("/allDTO")
    public List<UsuarioDTO> getAllUsuariosDTO() {
        return usuarioDTOService.getAllUsuarios();
    }

    @GetMapping("/all")
    public List<Usuario> getAllUsuarios() {
        return servicioUsuarios.listarUsuarios();
    }

    @PostMapping("/create")
    public ResponseEntity<Usuario> createUsuario(@RequestBody Usuario usuario) {
        return new ResponseEntity<>(servicioUsuarios.addUsuario(usuario), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUsuario(@PathVariable Integer id) {
        return servicioUsuarios.remUsuario(id) ?
                ResponseEntity.ok("Usuario eliminado.") :
                ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}