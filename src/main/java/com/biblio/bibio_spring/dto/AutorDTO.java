package com.biblio.bibio_spring.dto;

import com.biblio.bibio_spring.model.Autor;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AutorDTO {
    private Integer Id;
    private String nombre,apellido,telefono;
    public AutorDTO(Autor p_autor) {
        this.Id = p_autor.getId();
        this.nombre = p_autor.getNombre();
        this.apellido = p_autor.getApellido();
        this.telefono = p_autor.getTelefono();
    }
    

    
}
