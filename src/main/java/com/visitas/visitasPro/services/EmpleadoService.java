package com.visitas.visitasPro.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.visitas.visitasPro.model.Empleado;
import com.visitas.visitasPro.repository.EmpleadoRepository;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public List<Empleado> getAllEmpleados() {
        return empleadoRepository.findAll();
    }

    public Empleado saveEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    public Empleado findEmpleadoById(Long id) {
        return empleadoRepository.findById(id).orElseThrow(() -> new RuntimeException("Empleado not found with id: " + id));
    }

    public void deleteEmpleado(Empleado empleado) {
        empleadoRepository.delete(empleado);
    }

    public void updateEmpleado(Empleado empleado) {
        if (!empleadoRepository.existsById(empleado.getId())) {
            throw new RuntimeException("Empleado not found with id: " + empleado.getId());
        }
        empleadoRepository.save(empleado);
    }
    
}
