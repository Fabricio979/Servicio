package com.idat.ec3.service;

import com.idat.ec3.model.Producto;
import com.idat.ec3.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepo;

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listarProductos() {
        return productoRepo.findAll();
    }

    @Override
    public Optional<Producto> productoPorID(Integer id) {
        return productoRepo.findById(id);
    }

    @Override
    public Producto addProducto(Producto producto) {
        return productoRepo.save(producto);
    }

    @Override
    public Optional<Producto> actProducto(Integer id, Producto producto) {
        return productoRepo.findById(id).map(existing -> {
            existing.setNombre(producto.getNombre());
            existing.setPrecio(producto.getPrecio());
            existing.setCategoria(producto.getCategoria());
            return productoRepo.save(existing);
        });
    }

    @Override
    public boolean remProducto(Integer id) {
        if (productoRepo.existsById(id)) {
            productoRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
