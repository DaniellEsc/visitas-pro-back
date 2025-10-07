package com.visitas.visitasPro.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.visitas.visitasPro.model.Cliente;
import com.visitas.visitasPro.services.ClienteService;

@RestController
@RequestMapping("/clientes")
@CrossOrigin("*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> getAllClientes() {
        return clienteService.getAllClientes();
    }

    @PostMapping("/add-cliente")
    public ResponseEntity<?> createCliente(@RequestBody Cliente cliente, BindingResult result) {

        clienteService.saveCliente(cliente);
        return ResponseEntity.status(Response.SC_CREATED).body("Cliente creado con exito");
    }

    @GetMapping("/id")
    public ResponseEntity<Cliente> getClienteById(Long id) {
        Cliente cliente = clienteService.findClienteById(id);
        return ResponseEntity.ok(cliente);
    }

    @PutMapping("/update-cliente/{id}")
    public ResponseEntity<?> updateCliente(@RequestBody Cliente cliente, @PathVariable Long id) {
        Cliente existingCliente = clienteService.findClienteById(id);
        
        existingCliente.setNombre(cliente.getNombre());
        existingCliente.setApellido(cliente.getApellido());
        existingCliente.setDireccion(cliente.getDireccion());
        existingCliente.setTelefono(cliente.getTelefono());


        clienteService.updateCliente(existingCliente);
        return ResponseEntity.status(Response.SC_OK).body("Cliente actualizado con exito");
    }

    @DeleteMapping("/delete-cliente/{id}")
    public ResponseEntity<?> deleteCliente(@PathVariable Long id) {
        Cliente cliente = clienteService.findClienteById(id);
        clienteService.deleteCliente(cliente);
        return ResponseEntity.status(Response.SC_OK).body("Cliente eliminado con exito");
    }

}
