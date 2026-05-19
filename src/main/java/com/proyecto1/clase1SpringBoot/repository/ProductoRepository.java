package com.proyecto1.clase1SpringBoot.repository;

import com.proyecto1.clase1SpringBoot.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto,Long> {


}
