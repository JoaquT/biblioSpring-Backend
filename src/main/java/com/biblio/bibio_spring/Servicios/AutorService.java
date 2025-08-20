package com.biblio.bibio_spring.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblio.bibio_spring.LibrosRepositorio.AutorRepositorio;
import com.biblio.bibio_spring.model.Autor;



@Service
public class AutorService {
    @Autowired
    private AutorRepositorio repo_autor;
    public List<Autor> ListaAutor(){
        return repo_autor.findAll();
    }
    public Optional<Autor> BuscaId(long id){
        return repo_autor.findById(id);
    }
    public Optional<Autor> actualizar(long id, Autor datosNuevos) {
    return repo_autor.findById(id)
        .map(existente -> {
            existente.setNombre(datosNuevos.getNombre());
            existente.setApellido(datosNuevos.getApellido());
            existente.setTelefono(datosNuevos.getTelefono());
            return repo_autor.save(existente);
        });
}

    public Autor guardar(Autor autor){
        return (Autor) repo_autor.save(autor);
    }
    public void eliminar(long id){
        repo_autor.findById(id);
    }

}
