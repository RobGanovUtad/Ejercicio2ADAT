package com.tienda.examenextraordinaria2.repository;

import com.tienda.examenextraordinaria2.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByGenero(String genero);
    List<Libro> findByAutor(String autor);

}
