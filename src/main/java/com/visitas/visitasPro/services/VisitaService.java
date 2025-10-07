package com.visitas.visitasPro.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.visitas.visitasPro.model.Visita;
import com.visitas.visitasPro.repository.VisitaRepository;

@Service
public class VisitaService {
    
    @Autowired
    private VisitaRepository visitaRepository;

    public List<Visita> getAllVisitas() {
        return visitaRepository.findAll();
    }

    public Visita saveVisita(Visita visita) {
        return visitaRepository.save(visita);
    }

    public Visita findVisitaById(Long id) {
        return visitaRepository.findById(id).orElseThrow(() -> new RuntimeException("Visita not found with id: " + id));
    }

    public void deleteVisita(Long id) {
        visitaRepository.deleteById(id);
    }

    public void updateVisita(Visita visita) {
        if (!visitaRepository.existsById(visita.getId())) {
            throw new RuntimeException("Visita not found with id: " + visita.getId());
        }
        visitaRepository.save(visita);
    }
}
