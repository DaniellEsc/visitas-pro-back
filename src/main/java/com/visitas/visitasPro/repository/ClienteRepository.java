package com.visitas.visitasPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.visitas.visitasPro.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
}
