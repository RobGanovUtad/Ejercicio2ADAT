package com.tienda.examenextraordinaria2.controller;

import com.tienda.examenextraordinaria2.entity.Libro;
import com.tienda.examenextraordinaria2.service.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final  LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public List<Libro> getAll() {
        return libroService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> getById(@PathVariable Long id) {
        return libroService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/genero/{genero}")
    public List<Libro> getByGenero(@PathVariable String genero) {
        return libroService.findByGenero(genero);
    }

    @GetMapping("/autor/{autor}")
    public List<Libro> getByAutor(@PathVariable String autor) {
        return libroService.findByAutor(autor);
    }

}
