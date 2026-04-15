package com.idat.ec3.service;

import com.idat.ec3.model.MedicamentoDTO;
import com.idat.ec3.model.Tratamiento;
import com.idat.ec3.repository.TratamientoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class TratamientoServiceImpl implements TratamientoService{
    @Autowired
    private TratamientoRepository tratamientoRepo;

    @Autowired
    private RestTemplate restTemplate;
    @Override
    @Transactional
    public List<Tratamiento> listarTratamientos() {
        return tratamientoRepo.findAll(); }
    @Override
    public Optional<Tratamiento> tratamientosPorID(Integer id) {
        return tratamientoRepo.findById(id); }
    @Override
    public Tratamiento addTratamiento(Tratamiento tratamiento) {
        Tratamiento guardado = tratamientoRepo.save(tratamiento);
        try {
            Integer idMedicamentoRecetado = 1;
            String urlFarmacia = "http://farmacia-service/ventas/receta-externa/" + idMedicamentoRecetado;
            restTemplate.postForEntity(urlFarmacia, null, String.class);
            System.out.println("VETERINARIA: Receta enviada a la farmacia con éxito.");
        } catch (Exception e) {
            System.out.println("VETERINARIA AVISO: La farmacia no respondió. " + e.getMessage());
        }
        return guardado;
    }
    @Override
    public Optional<Tratamiento> actTratamiento(Integer id, Tratamiento tratamiento) {
        return tratamientoRepo.findById(id).map(existing -> {
            existing.setDescripcion(tratamiento.getDescripcion());
            existing.setCosto(tratamiento.getCosto());
            existing.setCita(tratamiento.getCita());
            return tratamientoRepo.save(existing);
        });
    }
    @Override public boolean remTratamiento(Integer id) {
        if (tratamientoRepo.existsById(id)) {
            tratamientoRepo.deleteById(id); return true; }
        return false;
    }
    @Override
    public Double calcularPresupuesto(Integer idTratamiento, Integer idMedicamento) {
        Tratamiento tratamiento = tratamientoRepo.findById(idTratamiento)
                .orElseThrow(() -> new RuntimeException("Tratamiento no encontrado"));
        Double costoTotal = tratamiento.getCosto();
        try {
            String urlFarmacia = "http://farmacia-service/ventas/receta-externa/" + idMedicamento;
            MedicamentoDTO medicamento = restTemplate.getForObject(urlFarmacia, MedicamentoDTO.class);
            if (medicamento != null && medicamento.getPrecio() != null) {
                costoTotal += medicamento.getPrecio();
            }
        } catch (Exception e) {
            System.out.println("No se pudo obtener el precio de la Farmacia. Usando solo costo base.");
        }
        return costoTotal;
    }
}
