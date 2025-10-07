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

import com.visitas.visitasPro.model.Empleado;
import com.visitas.visitasPro.services.EmpleadoService;

@RestController
@RequestMapping("/empleados")
@CrossOrigin
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping
    public List<Empleado> getAllEmpleados() {
        return empleadoService.getAllEmpleados();
    }

    @PostMapping("/add-empleado")
    public ResponseEntity<?> createEmpleado(@RequestBody Empleado empleado) {

        empleadoService.saveEmpleado(empleado);
        return ResponseEntity.status(Response.SC_CREATED).body("Cliente creado con exito");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmpleadoById(@PathVariable Long id) {
        Empleado empleado = empleadoService.findEmpleadoById(id);
        return ResponseEntity.ok(empleado);
    }
    

    @PutMapping("/update-empleado/{id}")
    public ResponseEntity<?> updateEmpleado(@RequestBody Empleado empleado, @PathVariable Long id) {
        Empleado existingEmpleado = empleadoService.findEmpleadoById(id);
        
        existingEmpleado.setNombre(empleado.getNombre());
        existingEmpleado.setCorreo(empleado.getCorreo());
        existingEmpleado.setTelefono(empleado.getTelefono());
        existingEmpleado.setCargo(empleado.getCargo());

        empleadoService.updateEmpleado(existingEmpleado);
        return ResponseEntity.status(Response.SC_OK).body("Empleado actualizado con exito");
    }

    @DeleteMapping("/delete-empleado/{id}")
    public ResponseEntity<?> deleteEmpleado(@PathVariable Long id) {
        Empleado empleado = empleadoService.findEmpleadoById(id);
        empleadoService.deleteEmpleado(empleado);
        return ResponseEntity.status(Response.SC_OK).body("Empleado eliminado con exito");
    }
}
