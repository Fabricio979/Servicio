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
public class UsuarioContoller {
    @Autowired
    private UsuarioServiceImpl servicioUsuarios;
    @Autowired private UsuarioDTOService usuarioDTOService;

    @GetMapping("/allDTO")
    public List<UsuarioDTO> getAllUsuariosDTO() {
        return usuarioDTOService.getAllUsuarios(); }
    @GetMapping("/all")
    public List<Usuario> getAllUsuarios() {
        return servicioUsuarios.listarUsuarios(); }
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getUsuarioById(@PathVariable Integer id) {
        return servicioUsuarios.usuariosPorID(id).map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping("/create") public ResponseEntity<Usuario> createUsuario(@RequestBody Usuario usuario) {
        // Al llamar a addUsuario, el ServiceImp se encarga de encriptar el password
        return new ResponseEntity<>(servicioUsuarios.addUsuario(usuario), HttpStatus.CREATED);
    }
    @PutMapping("/{id}") public ResponseEntity<Usuario> updateUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
        return servicioUsuarios.actUsuario(id, usuario).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}") public ResponseEntity<String> deleteUsuario(@PathVariable Integer id) {
        return servicioUsuarios.remUsuario(id) ? ResponseEntity.ok("Usuario eliminado con éxito.") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("No encontrado.");
    }
}
