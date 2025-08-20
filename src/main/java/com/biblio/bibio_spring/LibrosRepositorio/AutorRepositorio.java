package com.biblio.bibio_spring.LibrosRepositorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.biblio.bibio_spring.model.Autor;

@Repository
public interface AutorRepositorio extends JpaRepository<Autor,Long> {
    /*Dentro de la interfaz tambien se pueden definir metodos propios como este
     * @Query("SELECT p FROM Persona p WHERE p.nombre LIKE %:nombre%") 
    List<Persona> buscarPorNombreParcial(@Param("nombre") String nombre);
     * 
     */
}
