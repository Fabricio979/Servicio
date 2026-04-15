package com.idat.ec3.controller;

import com.idat.ec3.model.Cliente;
import com.idat.ec3.model.ClienteDTO;
import com.idat.ec3.service.ClienteDTOService;
import com.idat.ec3.service.ClienteServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteServiceImpl servicioClientes;

    @Autowired
    private ClienteDTOService clienteDTOService;

    @GetMapping("/allDTO")
    public List<ClienteDTO> getAllClientesDTO() {
        return clienteDTOService.getAllClientes();
    }

    @GetMapping("/all")
    public List<Cliente> getAllClientes() {
        return servicioClientes.listarClientes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable Integer id) {
        return servicioClientes.clientesPorID(id)
                .map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/create")
    public ResponseEntity<Cliente> createCliente(@RequestBody Cliente cliente) {
        return new ResponseEntity<>(servicioClientes.addCliente(cliente), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> updateCliente(@PathVariable Integer id, @RequestBody Cliente cliente) {
        return servicioClientes.actCliente(id, cliente)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCliente(@PathVariable Integer id) {
        return servicioClientes.remCliente(id) ?
                ResponseEntity.ok("Cliente eliminado con éxito.") :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("No encontrado.");
    }
}