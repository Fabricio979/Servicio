package com.idat.ec3.service;
import com.idat.ec3.model.Medicamento;
import java.util.List;
import java.util.Optional;

public interface MedicamentoService {
    List<Medicamento> listarMedicamentos();
    Optional<Medicamento> medicamentoPorID(Integer id);
    Medicamento addMedicamento(Medicamento medicamento);
    Optional<Medicamento> actMedicamento(Integer id, Medicamento medicamento);
    boolean remMedicamento(Integer id);
}