package com.visitas.visitasPro.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.visitas.visitasPro.model.ServicioRealizado;
import com.visitas.visitasPro.repository.ServicioRealizadoRepository;

@Service
public class ServicioRealizadoService {

    @Autowired
    private ServicioRealizadoRepository servicioRealizadoRepository;

    public List<ServicioRealizado> getAllServiciosRealizados() {
        return servicioRealizadoRepository.findAll();
    }

    public ServicioRealizado saveServicioRealizado(ServicioRealizado servicioRealizado) {
        return servicioRealizadoRepository.save(servicioRealizado);
    }

    public ServicioRealizado findServicioRealizadoById(Long id) {
        return servicioRealizadoRepository.findById(id).orElseThrow(() -> new RuntimeException("ServicioRealizado not found with id: " + id));
    }

    public void deleteServicioRealizado(ServicioRealizado servicioRealizado) {
        servicioRealizadoRepository.delete(servicioRealizado);
    }

    public void updateServicioRealizado(ServicioRealizado servicioRealizado) {
        if (!servicioRealizadoRepository.existsById(servicioRealizado.getId())) {
            throw new RuntimeException("ServicioRealizado not found with id: " + servicioRealizado.getId());
        }
        servicioRealizadoRepository.save(servicioRealizado);
    }
    
}
