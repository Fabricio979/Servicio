package com.idat.ec3.service;
import com.idat.ec3.model.Usuario;
import com.idat.ec3.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired private UsuarioRepository repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario u = repo.findByUsuario(username).orElseThrow(() -> new UsernameNotFoundException("No existe"));
        return new User(u.getUsuario(), u.getClave(),
                u.getRoles().stream().map(r -> new SimpleGrantedAuthority(r.getNombre())).collect(Collectors.toList()));
    }
}