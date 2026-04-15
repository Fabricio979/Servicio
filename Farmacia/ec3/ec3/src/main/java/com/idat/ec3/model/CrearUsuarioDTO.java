package com.idat.ec3.model;
import lombok.Data;
@Data
public class CrearUsuarioDTO {
    private String username;
    private String password;
    private String rol;
}