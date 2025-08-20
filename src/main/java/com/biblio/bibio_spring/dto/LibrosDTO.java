package com.biblio.bibio_spring.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.biblio.bibio_spring.model.Libros;

import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
public class LibrosDTO {
    private Integer Id;
    private String titulo,editorial,genero;
    private BigDecimal precio;
    private LocalDate fechaedicion;
    private AutorDTO autorDTO;
    public LibrosDTO(Libros p_libros) {
        this.Id = p_libros.getId();
        this.titulo = p_libros.getTitulo();
        this.editorial = p_libros.getEditorial();
        this.genero = p_libros.getGenero();
        this.precio = p_libros.getPrecio();
        this.fechaedicion = p_libros.getFechaedicion();
        autorDTO = new AutorDTO((p_libros.getAutor())); 
    }

    
}
