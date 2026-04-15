package com.idat.ec3.config;

import com.idat.ec3.model.Rol;
import com.idat.ec3.model.Usuario;
import com.idat.ec3.repository.RolRepository;
import com.idat.ec3.repository.UsuarioRepository;
import com.idat.ec3.service.UserDetailsServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private RolRepository rolRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        // 1. Extraemos el objeto de usuario que viene de Google
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");

        // 2. Buscamos en la BD usando el nombre de método exacto de tu Repo
        // Asegúrate que en UsuarioRepository diga: Optional<Usuario> findByUsuario(String usuario);
        Usuario usuario = usuarioRepo.findByUsuario(email).orElse(null);

        // 3. Si es la primera vez que entra con este correo, lo registramos
        if (usuario == null) {
            usuario = new Usuario();
            usuario.setUsuario(email); // Usamos setUsuario según tu clase Usuario

            // Generamos clave aleatoria segura y la encriptamos
            String randomPassword = UUID.randomUUID().toString();
            usuario.setClave(passwordEncoder.encode(randomPassword));
            usuario.setActivo(true); // Usamos setActivo según tu clase Usuario

            // Buscamos el Rol (Asegúrate de haberlo insertado en MySQL antes)
            Rol rol = rolRepo.findByNombre("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("Error: El rol ROLE_USER no existe en la base de datos"));

            usuario.setRoles(List.of(rol));

            // Guardamos el nuevo usuario de Google en nuestra base de datos veterinaria
            usuarioRepo.save(usuario);
        }

        // 4. Cargamos los detalles para generar nuestro propio Token JWT
        UserDetails userDetails = userDetailsService.loadUserByUsername(email);
        String jwt = jwtUtil.generateToken(userDetails);

        // 5. Respondemos al navegador con el JSON del Token
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"jwt\": \"" + jwt + "\"}");
    }
}