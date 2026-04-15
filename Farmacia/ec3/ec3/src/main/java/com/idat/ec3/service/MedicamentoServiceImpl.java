package com.idat.ec3.service;
import com.idat.ec3.model.Medicamento;
import com.idat.ec3.repository.MedicamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MedicamentoServiceImpl implements MedicamentoService {
    @Autowired private MedicamentoRepository medicamentoRepo;
    @Override public List<Medicamento> listarMedicamentos() { return medicamentoRepo.findAll(); }
    @Override public Optional<Medicamento> medicamentoPorID(Integer id) { return medicamentoRepo.findById(id); }
    @Override public Medicamento addMedicamento(Medicamento medicamento) { return medicamentoRepo.save(medicamento); }
    @Override public Optional<Medicamento> actMedicamento(Integer id, Medicamento med) {
        return medicamentoRepo.findById(id).map(e -> {
            e.setNombre(med.getNombre());
            e.setLaboratorio(med.getLaboratorio());
            e.setCliente(med.getCliente());
            return medicamentoRepo.save(e);
        });
    }
    @Override public boolean remMedicamento(Integer id) {
        if (medicamentoRepo.existsById(id)) { medicamentoRepo.deleteById(id); return true; }
        return false;
    }
}