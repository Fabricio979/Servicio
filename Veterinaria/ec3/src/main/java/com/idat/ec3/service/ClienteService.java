package com.idat.ec3.service;

import com.idat.ec3.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {
    List<Cliente> listarClientes();
    Optional<Cliente> clientesPorID(Integer id);
    Cliente addCliente(Cliente cliente);
    Optional<Cliente> actCliente(Integer id, Cliente cliente);
    boolean remCliente(Integer id);
}
