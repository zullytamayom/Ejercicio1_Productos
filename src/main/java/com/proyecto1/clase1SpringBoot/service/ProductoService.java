package com.proyecto1.clase1SpringBoot.service;

import com.proyecto1.clase1SpringBoot.model.Producto;
import com.proyecto1.clase1SpringBoot.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> findAll(){
        return productoRepository.findAll();
    }

    public Producto save(Producto producto){

        return productoRepository.save(producto);
    }

    public Optional<Producto> findById(Long id){
        return productoRepository.findById(id);
    }

    public void deleteById(Long id){
        productoRepository.deleteById(id);
    }

    public Producto update(Long id, Producto datos) {
        Producto existente = productoRepository.findById(id).orElse(null);
        if (existente == null) return null;
        existente.setNombre(datos.getNombre());
        existente.setPrecio(datos.getPrecio());
        existente.setStock(datos.getStock());
        existente.setCategoria(datos.getCategoria());
        return productoRepository.save(existente);
    }
}
