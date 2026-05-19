package com.proyecto1.clase1SpringBoot.repository;

import com.proyecto1.clase1SpringBoot.model.OrdenItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenRepository extends JpaRepository<OrdenItem,Long> {
}
