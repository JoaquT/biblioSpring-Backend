package com.biblio.bibio_spring.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.biblio.bibio_spring.Servicios.AutorService;
import com.biblio.bibio_spring.model.Autor;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping("/api/autores")
public class AutorController {
	@Autowired
    private AutorService serv_autor;
    @GetMapping
    public ResponseEntity<List<Autor>> listartodos() {
        List<Autor> autores = serv_autor.ListaAutor();
        return new ResponseEntity<>(autores,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Autor> buscar(@PathVariable Long id){
        java.util.Optional<Autor> autor = serv_autor.BuscaId(id);
        return autor
            .map(value -> new ResponseEntity<>(value, HttpStatus.OK))
            .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping
    public ResponseEntity<Autor>insertar(@RequestBody Autor in_autor){
        Autor insertado = serv_autor.guardar(in_autor);
        return new ResponseEntity<>(insertado,HttpStatus.CREATED);
    }
   @PutMapping("{id}")
public ResponseEntity<Autor> actualizarAutor(@PathVariable long id, @RequestBody Autor autor) {
    return serv_autor.actualizar(id, autor)
        .map(a -> new ResponseEntity<>(a, HttpStatus.OK))
        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAutor(@PathVariable long id){
        try{
            serv_autor.eliminar(id);
            return ResponseEntity.noContent().build();
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }




    
    
}
