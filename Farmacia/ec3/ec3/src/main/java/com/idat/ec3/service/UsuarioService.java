package com.idat.ec3.service;

import com.idat.ec3.model.CrearUsuarioDTO;
import com.idat.ec3.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    List<Usuario> listarUsuarios();
    Optional<Usuario> usuariosPorID(Integer id);
    Usuario addUsuario(Usuario usuario);
    Optional<Usuario> actUsuario(Integer id, Usuario usuario);
    boolean remUsuario(Integer id);

    void crearUsuario(CrearUsuarioDTO dto);
}
