package com.idat.ec3.service;
import com.idat.ec3.model.Venta;
import com.idat.ec3.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class VentaServiceImpl implements VentaService {

    @Autowired
    private VentaRepository ventaRepo;
    @Autowired
    private RestTemplate restTemplate;
    @Override
    public List<Venta> listarVentas() {
        return ventaRepo.findAll();
    }
    @Override
    public Optional<Venta> ventaPorID(Integer id) {
        return ventaRepo.findById(id);
    }

    @Override
    public Venta addVenta(Venta v) {
        Venta nuevaVenta = ventaRepo.save(v);
        try {
            Integer idMedicamento = v.getMedicamento().getIdMedicamento();
            Integer cantidadAReponer = 50;

            String urlAlmacen = "http://almacen-service/api/inventario/reponer/" + idMedicamento + "/" + cantidadAReponer;
            restTemplate.postForEntity(urlAlmacen, null, String.class);
            System.out.println("FARMACIA: Reposición solicitada al Almacén con éxito.");
        } catch (Exception e) {
            System.out.println("FARMACIA AVISO: Almacén desconectado o sin stock. " + e.getMessage());
        }
        return nuevaVenta;
    }

    @Override
    public Optional<Venta> actVenta(Integer id, Venta v) {
        return ventaRepo.findById(id).map(e -> {
            e.setFecha(v.getFecha());
            e.setComprobante(v.getComprobante());
            e.setMedicamento(v.getMedicamento());
            return ventaRepo.save(e);
        });
    }

    @Override
    public boolean remVenta(Integer id) {
        if (ventaRepo.existsById(id)) {
            ventaRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
