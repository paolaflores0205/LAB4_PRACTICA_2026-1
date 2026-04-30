package org.example.practicalab42026.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private Integer id;

    @Column(name = "nombre", length = 150)
    private String nombre;

    @Column(name = "apellido", length = 150)
    private String apellido;

    @Column(name = "pais", length = 100)
    private String pais;

    @Column(name = "fecha_nacimiento")
    private Date fechanacimiento;

    @Column(name = "correo", length = 150)
    private String correo;

    @Column(name = "created_at")
    private Timestamp createdat;




}
