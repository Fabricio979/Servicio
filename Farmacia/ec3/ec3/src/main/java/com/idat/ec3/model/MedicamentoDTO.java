package com.idat.ec3.model;
import lombok.Data;

@Data
public class MedicamentoDTO {
    private Integer idMedicamento;
    private String nombre;
    private String laboratorio;
    private Integer idCliente;
    private String nombreCliente;
}