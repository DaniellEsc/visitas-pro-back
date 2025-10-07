package com.visitas.visitasPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.visitas.visitasPro.model.Visita;

public interface VisitaRepository extends JpaRepository<Visita, Long> {
    
}
