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
public class EnvioMaritimoController {
    @Autowired
    EnvioMaritimoService envioMaritimoService;
    
    public EnvioMaritimoController() {
    }
    
    @GetMapping(value="/envio-maritimo")
    public List<EnvioMaritimo> getAllEnvioMaritimo(){
        return envioMaritimoService.getAllEnvioMaritimos();
    }           
    
    @GetMapping(value="/envio-maritimo/{id}")
    public EnvioMaritimo getEnvioMaritimoById(@PathVariable("id") @Min(1) Long id) {
        EnvioMaritimo envioMaritimo = envioMaritimoService.findById(id)
                                    .orElseThrow(()->new NotFoundException("EnvioMaritimo with "+id+" is Not Found!"));
        return envioMaritimo;
    }           
    @PostMapping(value="/envio-maritimo")
    public EnvioMaritimo addEnvioMaritimo(@Valid @RequestBody EnvioMaritimo envioMaritimo) {
        return envioMaritimoService.save(envioMaritimo);
    }           
    
    @PutMapping(value="/envio-maritimo/{id}")
    public EnvioMaritimo updateEnvioMaritimo(@PathVariable("id") @Min(1) Long id, @Valid @RequestBody EnvioMaritimo newEnvioMaritimo) {
        EnvioMaritimo envioMaritimo = envioMaritimoService.findById(id)
                                     .orElseThrow(()->new NotFoundException("EnvioMaritimo with "+id+" is Not Found!"));
        envioMaritimo.setTipoProducto(newEnvioMaritimo.getTipoProducto());
        envioMaritimo.setCantidadProducto(newEnvioMaritimo.getCantidadProducto());
        envioMaritimo.setFechaRegistro(newEnvioMaritimo.getFechaRegistro());
        envioMaritimo.setFechaEntrega(newEnvioMaritimo.getFechaEntrega());
        envioMaritimo.setPuertoEntrega(newEnvioMaritimo.getPuertoEntrega());
        envioMaritimo.setPrecioEnvio(newEnvioMaritimo.getPrecioEnvio());
        envioMaritimo.setNumeroFlota(newEnvioMaritimo.getNumeroFlota());
        envioMaritimo.setNumeroGuia(newEnvioMaritimo.getNumeroGuia());
        return envioMaritimoService.save(envioMaritimo);   
    }           
    
    @DeleteMapping(value="/envio-maritimo/{id}")
    public String deleteEnvioMaritimo(@PathVariable("id") @Min(1) Long id) {
        EnvioMaritimo envioMaritimo = envioMaritimoService.findById(id)
                                     .orElseThrow(()->new NotFoundException("EnvioMaritimo with "+id+" is Not Found!"));
        envioMaritimoService.deleteById(envioMaritimo.getId());
        return "EnvioMaritimo with ID :"+id+" is deleted";            
    }
}
