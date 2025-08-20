package com.biblio.bibio_spring.LibrosRepositorio;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.biblio.bibio_spring.model.Libros;

@Repository
public interface LibrosRepositorio extends JpaRepository<Libros, Integer> {
	List<Libros>findByPrecioGreaterThan(BigDecimal precio);
}
