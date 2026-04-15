package com.idat.ec3.service;

import com.idat.ec3.model.Cliente;
import com.idat.ec3.repository.ClienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService{
    @Autowired
    private ClienteRepository clienteRepo;
    @Override
    @Transactional
    public List<Cliente> listarClientes() {
        return clienteRepo.findAll(); }
    @Override
    public Optional<Cliente> clientesPorID(Integer id) {
        return clienteRepo.findById(id); }
    @Override
    public Cliente addCliente(Cliente cliente) {
        return clienteRepo.save(cliente); }
    @Override
    public Optional<Cliente> actCliente(Integer id, Cliente cliente) {
        return clienteRepo.findById(id).map(existing -> {
            existing.setNombre(cliente.getNombre());
            existing.setTelefono(cliente.getTelefono());
            return clienteRepo.save(existing);
        });
    }
    @Override
    public boolean remCliente(Integer id) {
        if (clienteRepo.existsById(id)) {
            clienteRepo.deleteById(id); return true;
        }
        return false;
    }
}
