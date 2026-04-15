package com.idat.ec3.service;

import com.idat.ec3.model.Usuario;
import com.idat.ec3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private UsuarioRepository usuarioRepo;


    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Usuario user = usuarioRepo.findByUsuario(username)
                .orElseThrow(() -> new UsernameNotFoundException("No existe"));

        List<GrantedAuthority> roles = user.getRoles().stream()
                .map(r -> new SimpleGrantedAuthority(r.getNombre()))
                .collect(Collectors.toList());
        ;

        return new org.springframework.security.core.userdetails.User(
                user.getUsuario(),
                user.getClave(),
                roles
        );
    }
}
