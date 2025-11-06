package com.ingeneo.practica.prueba.repositories;
import com.ingeneo.practica.prueba.models.EnvioTerrestre;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EnvioTerrestreRepository extends JpaRepository<EnvioTerrestre, Long> {
    
}