package com.tienda.examenextraordinaria2.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 300)
    private String titulo;

    @Column(nullable = false, length = 200)
    private String autor;

    @Column(nullable = false, length = 20, unique = true)
    private String isbn;

    @Column(nullable = false)
    private Integer anio_publicacion;

    @Column(nullable = false)
    private String genero;

    @Column(nullable = false)
    private Boolean disponible = true;

    public Libro() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn () { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public Integer getAnio_publicacion() { return anio_publicacion; }
    public void setAnio_publicacion(Integer anio_publicacion) { this.anio_publicacion = anio_publicacion; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }


    //SQL INSERT: INSERT INTO libros (titulo, autor, isbn, anio_publicacion, genero, disponible) VALUES ('El Gran Gatsby', 'F. Scott Fitzgerald', '9780743273565', 1925, 'Novela', true);

}
