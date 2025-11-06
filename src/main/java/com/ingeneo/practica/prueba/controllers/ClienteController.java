package com.ingeneo.practica.prueba.controllers;
import com.ingeneo.practica.prueba.repositories.*;
import com.ingeneo.practica.prueba.services.*;
import com.ingeneo.practica.prueba.models.*;
import com.ingeneo.practica.prueba.exceptions.*;

import java.util.List;
import javax.validation.Valid;
import javax.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ClienteController {
    @Autowired
    ClienteService clienteService;
    
    public ClienteController() {}
    
    @GetMapping(value="/cliente")
    public List<Cliente> getAllCliente(){
        return clienteService.getAllClientes();
    }           
    
    @GetMapping(value="/cliente/{id}")
    public Cliente getClienteById(@PathVariable("id") String id) {
        Cliente Cliente = clienteService.findById(id)
                                    .orElseThrow(()->new NotFoundException("Cliente with "+id+" is Not Found!"));
        return Cliente;
    }           
    @PostMapping(value="/cliente")
    public Cliente addCliente(@Valid @RequestBody Cliente Cliente) {
        return clienteService.save(Cliente);
    }           
    
    @PutMapping(value="/cliente/{id}")
    public Cliente updateCliente(@PathVariable("id") String id, @Valid @RequestBody Cliente newCliente) {
        Cliente cliente = clienteService.findById(id)
                                     .orElseThrow(()->new NotFoundException("Cliente with "+id+" is Not Found!"));
        cliente.setNombre(newCliente.getNombre());
        cliente.setDireccion(newCliente.getDireccion());
        cliente.setTelefono(newCliente.getTelefono());
        return clienteService.save(cliente);   
    }           
    
    @DeleteMapping(value="/cliente/{id}")
    public String deleteCliente(@PathVariable("id") String id) {
        Cliente Cliente = clienteService.findById(id)
                                     .orElseThrow(()->new NotFoundException("Cliente with "+id+" is Not Found!"));
        clienteService.deleteById(Cliente.getId());
        return "Cliente with ID :"+id+" is deleted";            
    }
}
