package com.visitas.visitasPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.visitas.visitasPro.model.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    
}
