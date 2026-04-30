package org.example.practicalab42026.repository;

import org.example.practicalab42026.entity.Libros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibrosRepository extends JpaRepository<Libros,Integer> {


    List<Libros> findByCategoriaId(Integer idCategoria);

}
