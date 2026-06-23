package com.tienda.examenextraordinaria2.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.tienda.examenextraordinaria2.entity.Libro;
import com.tienda.examenextraordinaria2.repository.LibroRepository;

@Service
public class LibroService {

    private final  LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> findAll() {
        return libroRepository.findAll();
    }

    public Optional<Libro> findById(Long id) {
        return libroRepository.findById(id);
    }

    public List<Libro> findByGenero(String genero) {
        return libroRepository.findByGenero(genero);
    }

    public List<Libro> findByAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }


}
