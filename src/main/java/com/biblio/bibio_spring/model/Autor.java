package com.biblio.bibio_spring.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //lombok es una biblioteca que ayuda a reducir la redundancia de codigo de las clases, modifica el tiempo de compilacion para insertar el codigo generado sin hacerlo manualmente, al usar @Data ya no se tiene que escribir los getters,setters y metodos por defecto que tenga la clase, se hacen automaticamente
@NoArgsConstructor //genera un constructor sin argumentos
@Entity
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;
    private String nombre,apellido,telefono;
    /* 
    @OneToMany
    List<Libros>libros;*/
}
