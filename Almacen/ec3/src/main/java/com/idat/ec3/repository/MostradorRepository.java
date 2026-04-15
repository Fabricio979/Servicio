package com.idat.ec3.repository;

import com.idat.ec3.model.Mostrador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MostradorRepository extends JpaRepository<Mostrador, Integer> {
    Optional<Mostrador> findByProducto_IdProducto(Integer idProducto);
}
