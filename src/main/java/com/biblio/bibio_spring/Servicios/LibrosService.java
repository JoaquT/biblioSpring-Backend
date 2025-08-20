package com.biblio.bibio_spring.Servicios;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblio.bibio_spring.LibrosRepositorio.LibrosRepositorio;
import com.biblio.bibio_spring.model.Libros;

@Service
public class LibrosService {
    @Autowired
    private LibrosRepositorio repo_libros;
    public List<Libros> listartodos(){
        return repo_libros.findAll();
    }
    public Optional<Libros> BuscaId(int id){
        return repo_libros.findById(id);
    }
    public Libros guardar(Libros libro){
        return (Libros) repo_libros.save(libro);
    }

    public Optional<Libros> actualizar(int id, Libros datosNuevos) {
    return repo_libros.findById(id)
        .map(existente -> {
            existente.setTitulo(datosNuevos.getTitulo());
            existente.setEditorial(datosNuevos.getEditorial());
            existente.setGenero(datosNuevos.getGenero());
            existente.setAutor(datosNuevos.getAutor());
            existente.setPrecio(datosNuevos.getPrecio());
            existente.setFechaedicion(datosNuevos.getFechaedicion());
            return repo_libros.save(existente);
        });
}
    public List<Libros>preciosmayoresalibro(BigDecimal precio){
        return repo_libros.findByPrecioGreaterThan(precio);
    }

    public void eliminar(int id){
        repo_libros.deleteById(id);
    }

}
