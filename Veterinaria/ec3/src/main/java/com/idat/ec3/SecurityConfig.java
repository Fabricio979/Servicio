package com.idat.ec3;

import com.idat.ec3.config.JwtRequestFilter;

import com.idat.ec3.config.OAuth2LoginSuccessHandler;
import com.idat.ec3.service.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private OAuth2LoginSuccessHandler oAuth2LoginSuccessHandler;

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception{
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/authenticate").permitAll()
                        .requestMatchers("/auth/crear-usuario").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/clientes/**", "/mascotas/**", "/citas/**", "/tratamientos/**","/citas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/clientes/**", "/mascotas/**", "/citas/**", "/tratamientos/**","/citas/**").hasAnyRole("ADMIN", "USER")                        .requestMatchers(HttpMethod.POST, "/clientes/**", "/mascotas/**", "/citas/**", "/tratamientos/**","/citas/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.PUT, "/clientes/**", "/mascotas/**", "/citas/**", "/tratamientos/**","/citas/**").hasAnyRole("ADMIN", "USER")
                        .anyRequest().authenticated()

                )
                .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class)
                .httpBasic(Customizer.withDefaults())
                .userDetailsService(userDetailsService)

                .oauth2Login(oauth2 -> oauth2
                .successHandler(oAuth2LoginSuccessHandler)
                )

                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();
    }
}
