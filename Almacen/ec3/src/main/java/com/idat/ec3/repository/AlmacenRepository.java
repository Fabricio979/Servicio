package com.idat.ec3.repository;

import com.idat.ec3.model.Almacen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AlmacenRepository extends JpaRepository<Almacen, Integer> {
    Optional<Almacen> findByProducto_IdProducto(Integer idProducto);
}
