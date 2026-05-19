package com.proyecto1.clase1SpringBoot.controller;


import com.proyecto1.clase1SpringBoot.model.Producto;
import com.proyecto1.clase1SpringBoot.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/producto")
public class ProductoController {
    private final ProductoService productoService;


    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> getProduct(){
        List<Producto> producto = productoService.findAll();
        return new ResponseEntity<>(producto, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Producto> postProducto(@RequestBody Producto producto){

        Producto productoNuevo = productoService.save(producto);

        return new ResponseEntity<>(productoNuevo, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
        public void getProductById(@PathVariable Long id){
        productoService.deleteById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
        Producto updateProduct = productoService.update(id, producto);
        return new ResponseEntity<>(updateProduct, HttpStatus.OK);
    }
}
