package org.example.practicalab42026.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "libros")
public class Libros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private Integer id;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "fecha_publicacion")
    private LocalDate fecha_publicacion;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categorias categoria;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @Column(name = "isbn",  length = 20)
    private String isbn;

    @Column(name = "paginas")
    private Integer paginas;

    @Column(name = "idioma",  length = 50)
    private String idioma;

    @Column(name = "cantidad_total")
    private Integer cantidadtotal;

    @Column(name = "cantidad_disponible")
    private Integer cantidaddisponible;

    @Column(name = "created_at")
    private Timestamp createdat;


}
