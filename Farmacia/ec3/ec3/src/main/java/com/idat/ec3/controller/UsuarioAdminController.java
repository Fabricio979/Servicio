package com.idat.ec3.controller;

import com.idat.ec3.model.CrearUsuarioDTO;
import com.idat.ec3.service.UsuarioServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UsuarioAdminController {

    @Autowired
    private UsuarioServiceImpl usuarioService;

    @PostMapping("/crear-usuario")
    public String crear(@RequestBody CrearUsuarioDTO dto) {
        usuarioService.crearUsuario(dto);
        return "Usuario de farmacia creado con éxito";
    }
}