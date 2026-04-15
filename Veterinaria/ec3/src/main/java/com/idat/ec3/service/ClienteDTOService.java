package com.idat.ec3.service;

import com.idat.ec3.model.Cliente;
import com.idat.ec3.model.ClienteDTO;
import com.idat.ec3.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteDTOService {
    @Autowired
    private ClienteRepository clienteRepo;
    public List<ClienteDTO> getAllClientes() {
        return clienteRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    private ClienteDTO mapToDTO(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setIdCliente(cliente.getIdCliente());
        dto.setNombre(cliente.getNombre());
        dto.setTelefono(cliente.getTelefono());
        return dto;
    }
}
