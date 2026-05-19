package com.proyecto1.clase1SpringBoot.service;

import com.proyecto1.clase1SpringBoot.model.Cliente;
import com.proyecto1.clase1SpringBoot.model.Producto;
import com.proyecto1.clase1SpringBoot.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> findAllClients(){
        return clienteRepository.findAll();
    }

    public Cliente saveClients(Cliente cliente){

        return clienteRepository.save(cliente);
    }

    public Optional<Cliente> findByIdClients(Long id){
        return clienteRepository.findById(id);
    }

    public void deleteByIdClients(Long id){
        clienteRepository.deleteById(id);
    }

    public Cliente updateClients(Long id, Cliente datos) {
        Cliente existente =   clienteRepository.findById(id).orElse(null);
        if (existente == null) return null;
        existente.setNombre(datos.getNombre());
        existente.setEmail(datos.getEmail());
        existente.setOrdenes(datos.getOrdenes());
        return clienteRepository.save(existente);
    }

}
