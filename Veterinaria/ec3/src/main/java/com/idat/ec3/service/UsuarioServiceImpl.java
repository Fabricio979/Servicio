package com.idat.ec3.service;

import com.idat.ec3.model.CrearUsuarioDTO;
import com.idat.ec3.model.Rol;
import com.idat.ec3.model.Usuario;
import com.idat.ec3.repository.RolRepository;
import com.idat.ec3.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService{
    @Autowired
    private UsuarioRepository usuarioRepo;
    @Autowired
    private RolRepository rolRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public List<Usuario> listarUsuarios() {
        return usuarioRepo.findAll(); }
    @Override
    public Optional<Usuario> usuariosPorID(Integer id) {
        return usuarioRepo.findById(id); }

    @Override
    public Usuario addUsuario(Usuario usuario) {
        usuario.setClave(passwordEncoder.encode(usuario.getClave()));
        return usuarioRepo.save(usuario);
    }

    @Override
    public Optional<Usuario> actUsuario(Integer id, Usuario usuario) {
        return usuarioRepo.findById(id).map(existing -> {
            existing.setUsuario(usuario.getUsuario());
            existing.setActivo(usuario.getActivo());
            existing.setRoles(usuario.getRoles());
            if(usuario.getClave() != null && !usuario.getClave().isEmpty()){
                existing.setClave(passwordEncoder.encode(usuario.getClave()));
            }
            return usuarioRepo.save(existing);
        });
    }

    @Override
    public boolean remUsuario(Integer id) {
        if (usuarioRepo.existsById(id)) {
            usuarioRepo.deleteById(id); return true; }
        return false;
    }

    @Override
    public void crearUsuario(CrearUsuarioDTO dto) {
        if(usuarioRepo.findByUsuario(dto.getUsername()).isPresent()){
            throw new RuntimeException("Usuario ya existe");
        }

        Usuario u = new Usuario();
        u.setUsuario(dto.getUsername());
        u.setClave(passwordEncoder.encode(dto.getPassword()));
        u.setActivo(true);

        Rol rol = rolRepo.findByNombre("ROLE_" + dto.getRol())
                .orElseThrow(() -> new RuntimeException("Error: El rol no existe en la base de datos"));

        u.setRoles(List.of(rol));

        // 4. Guardamos
        usuarioRepo.save(u);
    }
}
