package com.visitas.visitasPro.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.visitas.visitasPro.model.Cliente;
import com.visitas.visitasPro.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    public Cliente saveCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente findClienteById(Long id) {
        return clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente not found with id: " + id));
    }

    public void deleteCliente(Cliente cliente) {
        clienteRepository.delete(cliente);
    }

    public void updateCliente(Cliente cliente) {
        if (!clienteRepository.existsById(cliente.getId())) {
            throw new RuntimeException("Cliente not found with id: " + cliente.getId());
        }
        clienteRepository.save(cliente);
    }

    


    
}
