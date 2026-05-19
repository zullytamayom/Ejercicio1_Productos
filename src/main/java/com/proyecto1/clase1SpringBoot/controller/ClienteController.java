package com.proyecto1.clase1SpringBoot.controller;


import com.proyecto1.clase1SpringBoot.model.Cliente;
import com.proyecto1.clase1SpringBoot.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @Autowired
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> getAllClients() {
        List<Cliente> cliente = clienteService.findAllClients();
        return new ResponseEntity<>(cliente, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getById(@PathVariable Long id) {
        Optional<Cliente> clienteOptional = clienteService.findByIdClients(id);

        if (clienteOptional.isPresent()) {
            return new ResponseEntity<>(clienteOptional.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        return clienteService.saveClients(cliente);
    }

    @PutMapping("/{id}")
    public Cliente updateClient(@PathVariable Long id, @RequestBody Cliente datos) {
        return clienteService.updateClients(id, datos);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clienteService.deleteByIdClients(id);
    }
}
