package org.example.practicalab42026.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "usuarios")
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private Integer id;

    @Column(name = "nombre", length = 150)
    private String nombre;

    @Column(name = "apellido", length = 150)
    private String apellido;

    @Column(name = "correo", length = 150)
    private String correo;


    @Column(name = "telefono",  length = 20)
    private String telefono;

    @Column(name = "carnet_id")
    private String carnet_id;

    @Column(name = "fecha_registro")
    private LocalDate fecharegistro;


}
