package org.example.practicalab42026.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "prestamos")
public class Prestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuarios usuario;

    @ManyToOne
    @JoinColumn(name = "libro_id")
    private Libros libro;



    @Column(name = "fecha_prestamo")
    private LocalDate fechaprestamo;

    @Column(name = "fecha_vencimiento")
    private LocalDate fechavencimiento;
}
