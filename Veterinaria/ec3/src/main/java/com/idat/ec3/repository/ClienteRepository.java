package com.idat.ec3.repository;

import com.idat.ec3.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClienteRepository extends JpaRepository<Cliente,Integer>{
}
