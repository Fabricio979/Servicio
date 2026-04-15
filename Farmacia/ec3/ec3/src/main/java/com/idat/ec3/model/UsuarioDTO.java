package com.idat.ec3.model;
import lombok.Data;
import java.util.List;
@Data
public class UsuarioDTO {
    private Integer id;
    private String username;
    private Boolean enabled;
    private List<String> roles;
}