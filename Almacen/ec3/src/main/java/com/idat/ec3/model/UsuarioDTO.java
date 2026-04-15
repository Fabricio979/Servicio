package com.idat.ec3.model;

import java.util.List;

public class UsuarioDTO {
    private Integer id;
    private String usuario;
    private Boolean activo;
    private List<RolDTO> roles; // Relación con el DTO anterior

    // Constructor vacío
    public UsuarioDTO() {
    }

    // Constructor con parámetros (Asegúrate de que el orden coincida con UsuarioDTOService)
    public UsuarioDTO(Integer id, String usuario, Boolean activo, List<RolDTO> roles) {
        this.id = id;
        this.usuario = usuario;
        this.activo = activo;
        this.roles = roles;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
    public List<RolDTO> getRoles() { return roles; }
    public void setRoles(List<RolDTO> roles) { this.roles = roles; }
}
