package com.biblio.bibio_spring.Controller;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.biblio.bibio_spring.Servicios.LibrosService;
import com.biblio.bibio_spring.model.Libros;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/api/libros")
public class LibrosController {
    @Autowired
    private LibrosService serv_libro;
    @GetMapping
    public ResponseEntity<List<Libros>> listartodos() {
        List<Libros> libros = serv_libro.listartodos();
        return new ResponseEntity<>(libros,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Libros> buscar(@PathVariable int id){
        java.util.Optional<Libros> libros = serv_libro.BuscaId(id);
        return libros
            .map(value -> new ResponseEntity<>(value, HttpStatus.OK))
            .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping
    public ResponseEntity<Libros>insertar(@RequestBody Libros in_libros){
        Libros insertado = serv_libro.guardar(in_libros);
        return new ResponseEntity<>(insertado,HttpStatus.CREATED);
    }
    @PutMapping("{id}")
public ResponseEntity<Libros> actualizarLibro(@PathVariable int id, @RequestBody Libros libro) {
    return serv_libro.actualizar(id, libro)
        .map(a -> new ResponseEntity<>(a, HttpStatus.OK))
        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
}
    @DeleteMapping("{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Integer id){
        try{
            serv_libro.eliminar(id);
            return ResponseEntity.noContent().build();
        }catch(EntityNotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/mayor/{precio}")
    public ResponseEntity<List<Libros>> buscarlibrosmayoresalibro(@PathVariable BigDecimal precio) {
        List<Libros> libros = serv_libro.preciosmayoresalibro(precio);
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }
    


}
