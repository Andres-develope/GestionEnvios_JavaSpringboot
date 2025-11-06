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
public class EnvioTerrestreController {
    @Autowired
    EnvioTerrestreService envioTerrestreService;
    
    public EnvioTerrestreController() {
    }
    
    @GetMapping(value="/envio-terrestre")
    public List<EnvioTerrestre> getAllEnvioTerrestre(){
        return envioTerrestreService.getAllEnvioTerrestres();
    }           
    
    @GetMapping(value="/envio-terrestre/{id}")
    public EnvioTerrestre getEnvioTerrestreById(@PathVariable("id") @Min(1) Long id) {
        EnvioTerrestre envioTerrestre = envioTerrestreService.findById(id)
                                    .orElseThrow(()->new NotFoundException("EnvioTerrestre with "+id+" is Not Found!"));
        return envioTerrestre;
    }           
    @PostMapping(value="/envio-terrestre")
    public EnvioTerrestre addEnvioTerrestre(@Valid @RequestBody EnvioTerrestre envioTerrestre) {
        return envioTerrestreService.save(envioTerrestre);
    }           
    
    @PutMapping(value="/envio-terrestre/{id}")
    public EnvioTerrestre updateEnvioTerrestre(@PathVariable("id") @Min(1) Long id, @Valid @RequestBody EnvioTerrestre newEnvioTerrestre) {
        EnvioTerrestre envioTerrestre = envioTerrestreService.findById(id)
                                     .orElseThrow(()->new NotFoundException("EnvioTerrestre with "+id+" is Not Found!"));
        envioTerrestre.setTipoProducto(newEnvioTerrestre.getTipoProducto());
        envioTerrestre.setCantidadProducto(newEnvioTerrestre.getCantidadProducto());
        envioTerrestre.setFechaRegistro(newEnvioTerrestre.getFechaRegistro());
        envioTerrestre.setFechaEntrega(newEnvioTerrestre.getFechaEntrega());
        envioTerrestre.setBodegaEntrega(newEnvioTerrestre.getBodegaEntrega());
        envioTerrestre.setPrecioEnvio(newEnvioTerrestre.getPrecioEnvio());
        envioTerrestre.setPlaca(newEnvioTerrestre.getPlaca());
        envioTerrestre.setNumeroGuia(newEnvioTerrestre.getNumeroGuia());
        return envioTerrestreService.save(envioTerrestre);   
    }           
    
    @DeleteMapping(value="/envio-terrestre/{id}")
    public String deleteEnvioTerrestre(@PathVariable("id") @Min(1) Long id) {
        EnvioTerrestre envioTerrestre = envioTerrestreService.findById(id)
                                     .orElseThrow(()->new NotFoundException("EnvioTerrestre with "+id+" is Not Found!"));
        envioTerrestreService.deleteById(envioTerrestre.getId());
        return "EnvioTerrestre with ID :"+id+" is deleted";            
    }
}
