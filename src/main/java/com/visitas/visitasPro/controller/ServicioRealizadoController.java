package com.visitas.visitasPro.controller;

import java.util.List;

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

import com.visitas.visitasPro.model.ServicioRealizado;
import com.visitas.visitasPro.services.ServicioRealizadoService;

@RestController
@RequestMapping("/servicios-realizados")
@CrossOrigin
public class ServicioRealizadoController {

    @Autowired
    private ServicioRealizadoService sRealizadoService;
    
    @GetMapping
    public List<ServicioRealizado> getAllServiciosRealizados() {
        return sRealizadoService.getAllServiciosRealizados();
    }

     @PostMapping("/add-servicio")
     public ResponseEntity<?> createServicioRealizado(@RequestBody ServicioRealizado sRealizado) {

        sRealizadoService.saveServicioRealizado(sRealizado);
        return ResponseEntity.status(201).body("Servicio creado con exito"); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getServicioRealizadoById(@PathVariable Long id) {
        ServicioRealizado sRealizado = sRealizadoService.findServicioRealizadoById(id);
        return ResponseEntity.ok(sRealizado);
    }

    @PutMapping("/update-servicio/{id}") 
    public ResponseEntity<?> updateServicioRealizado(@RequestBody ServicioRealizado sRealizado, @PathVariable Long id) {
        ServicioRealizado existingSRealizado = sRealizadoService.findServicioRealizadoById(id);
        
        existingSRealizado.setDescripcion(sRealizado.getDescripcion());
        existingSRealizado.setPrecio(sRealizado.getPrecio());
       
        sRealizadoService.updateServicioRealizado(existingSRealizado);
        return ResponseEntity.status(200).body("Servicio actualizado con exito");
    }

    @DeleteMapping("/delete-servicio/{id}")
    public ResponseEntity<?> deleteServicioRealizado(@PathVariable Long id) {
        ServicioRealizado sRealizado = sRealizadoService.findServicioRealizadoById(id);
        sRealizadoService.deleteServicioRealizado(sRealizado);
        return ResponseEntity.status(200).body("Servicio eliminado con exito");
    }



}