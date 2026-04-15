package com.idat.ec3.model;
import lombok.Data;
import java.time.LocalDate;

@Data
public class VentaDTO {
    private Integer idVenta;
    private LocalDate fecha;
    private String comprobante;
    private Integer idMedicamento;
    private String nombreMedicamento;
}