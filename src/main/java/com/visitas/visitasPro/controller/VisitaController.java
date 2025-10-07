package com.visitas.visitasPro.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.visitas.visitasPro.model.Visita;
import com.visitas.visitasPro.services.VisitaService;

@RestController
@RequestMapping("/visitas")
@CrossOrigin
public class VisitaController {

    @Autowired
    private VisitaService visitaService;


    @GetMapping
    public List<Visita> getAllVisitas() {
        return visitaService.getAllVisitas();
    }

    @PostMapping("/add-visita")
     public ResponseEntity<?> createVisita(@RequestBody Visita visita) {

        visitaService.saveVisita(visita);
        return ResponseEntity.status(201).body("Servicio creado con exito"); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getVisitaById(@PathVariable Long id) {
        Visita visita = visitaService.findVisitaById(id);
        return ResponseEntity.ok(visita);
    }

    @PutMapping("/update-visita/{id}")
    public ResponseEntity<?> updateVisita(@RequestBody Visita visita, @PathVariable Long id) {
        Visita existingVisita = visitaService.findVisitaById(id);
        
        existingVisita.setFecha(visita.getFecha());
        existingVisita.setObservaciones(visita.getObservaciones());

        visitaService.updateVisita(existingVisita);
        
        return ResponseEntity.status(Response.SC_OK).body("visita actualizada con exito");
    }

    @DeleteMapping("/delete-visita/{id}")
    public ResponseEntity<?> deleteVisita(@PathVariable Long id) {
        visitaService.deleteVisita(id);
        return ResponseEntity.status(Response.SC_OK).body("visita eliminada con exito");
    }
}
