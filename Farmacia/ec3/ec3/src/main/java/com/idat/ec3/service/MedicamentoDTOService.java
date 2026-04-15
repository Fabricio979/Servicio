package com.idat.ec3.service;
import com.idat.ec3.model.Medicamento;
import com.idat.ec3.model.MedicamentoDTO;
import com.idat.ec3.repository.MedicamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicamentoDTOService {
    @Autowired private MedicamentoRepository repo;
    public List<MedicamentoDTO> getAllMedicamentos() {
        return repo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    private MedicamentoDTO mapToDTO(Medicamento m) {
        MedicamentoDTO d = new MedicamentoDTO();
        d.setIdMedicamento(m.getIdMedicamento());
        d.setNombre(m.getNombre());
        d.setLaboratorio(m.getLaboratorio());
        if(m.getCliente() != null) {
            d.setIdCliente(m.getCliente().getIdCliente());
            d.setNombreCliente(m.getCliente().getNombre());
        }
        return d;
    }
}