package com.idat.ec3.service;

import com.idat.ec3.model.Almacen;
import com.idat.ec3.model.Mostrador;
import com.idat.ec3.model.Movimiento;
import com.idat.ec3.model.Producto;
import com.idat.ec3.repository.AlmacenRepository;
import com.idat.ec3.repository.MostradorRepository;
import com.idat.ec3.repository.MovimientoRepository;
import com.idat.ec3.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class InventarioService {

    @Autowired private ProductoRepository productoRepo;
    @Autowired private AlmacenRepository almacenRepo;
    @Autowired private MostradorRepository mostradorRepo;
    @Autowired private MovimientoRepository movimientoRepo;

    // Obtiene el usuario logueado en ese momento
    private String getUsuarioActual() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    // 1. Ingresar mercadería (Proveedor -> Almacén)
    @Transactional
    public void ingresarAlmacen(Integer idProducto, Integer cantidad) {
        Producto prod = productoRepo.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Almacen almacen = almacenRepo.findByProducto_IdProducto(idProducto).orElse(new Almacen());
        almacen.setProducto(prod);
        almacen.setStockActual(almacen.getStockActual() == null ? cantidad : almacen.getStockActual() + cantidad);
        almacenRepo.save(almacen);

        registrarKardex(prod, "INGRESO_PROVEEDOR", cantidad);
    }

    // 2. Abastecer tienda (Almacén -> Mostrador)
    @Transactional
    public void trasladarAMostrador(Integer idProducto, Integer cantidad) {
        Almacen almacen = almacenRepo.findByProducto_IdProducto(idProducto)
                .orElseThrow(() -> new RuntimeException("No hay stock en almacén para este producto"));

        if (almacen.getStockActual() < cantidad) {
            throw new RuntimeException("Stock insuficiente en almacén");
        }

        almacen.setStockActual(almacen.getStockActual() - cantidad);
        almacenRepo.save(almacen);

        Producto prod = productoRepo.findById(idProducto).get();
        Mostrador mostrador = mostradorRepo.findByProducto_IdProducto(idProducto).orElse(new Mostrador());
        mostrador.setProducto(prod);
        mostrador.setStockVenta(mostrador.getStockVenta() == null ? cantidad : mostrador.getStockVenta() + cantidad);
        mostradorRepo.save(mostrador);

        registrarKardex(prod, "TRASLADO_MOSTRADOR", cantidad);
    }

    // Registra la historia automáticamente
    private void registrarKardex(Producto prod, String tipo, Integer cantidad) {
        Movimiento mov = new Movimiento();
        mov.setProducto(prod);
        mov.setTipoMovimiento(tipo);
        mov.setCantidad(cantidad);
        mov.setFecha(LocalDateTime.now());
        mov.setUsuarioResponsable(getUsuarioActual());
        movimientoRepo.save(mov);
    }
}
