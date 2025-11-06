package com.ingeneo.practica.prueba.models;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Entity;
import java.io.Serializable;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente implements Serializable  {
  private static final long serialVersionUID = 1L;
  
    @Id
    private String id;
 
    @Column
    private String nombre;
 
    @Column
    private String direccion;
    
    @Column
    private String telefono;
}