package com.ingeneo.practica.prueba.models;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import javax.persistence.GenerationType;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Entity;
import java.io.Serializable;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnvioMaritimo implements Serializable{
  private static final long serialVersionUID = 1L;
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;  
  
  @Column
  private String cliente;
  
  @Column
  private String tipoProducto;
  
  @Column
  private Integer cantidadProducto;
  
  @Column
  private String fechaRegistro;
  
  @Column
  private String fechaEntrega;
  
  @Column
  private String puertoEntrega;
  
  @Column
  private Integer precioEnvio;
  
  @Column
  @Pattern(regexp = "^[A-Za-z][A-Za-z][A-Za-z][0-9][0-9][0-9][0-9][A-Za-z]$")
  private String numeroFlota;
  
  @Column
  @Size(min=10, max=10)
  private String numeroGuia;
}