package com.visitas.visitasPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.visitas.visitasPro.model.ServicioRealizado;

public interface ServicioRealizadoRepository extends JpaRepository<ServicioRealizado, Long> {
    
}
