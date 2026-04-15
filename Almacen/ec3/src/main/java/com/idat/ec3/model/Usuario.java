package com.idat.ec3.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Aquí guardaremos el correo de Google o el nombre de usuario manual
    @Column(unique = true, nullable = false)
    private String usuario;

    // Aquí guardaremos la clave encriptada (o el UUID generado para Google)
    @Column(nullable = false)
    private String clave;

    // Representa si el usuario está habilitado (lo que antes llamabas enabled)
    private Boolean activo;

    // Relación ManyToMany con Roles (EAGER para que cargue los permisos al loguear)
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name="usuarios_roles",
            joinColumns=@JoinColumn(name="usuario_id"),
            inverseJoinColumns=@JoinColumn(name="rol_id")
    )
    private List<Rol> roles;

    // Constructor vacío obligatorio para JPA
    public Usuario() {
    }

    // --- GETTERS Y SETTERS ---

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public List<Rol> getRoles() {
        return roles;
    }

    public void setRoles(List<Rol> roles) {
        this.roles = roles;
    }
}
