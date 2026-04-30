package org.example.practicalab42026.controller;


import org.example.practicalab42026.entity.Libros;
import org.example.practicalab42026.repository.LibrosRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
@Controller
@RequestMapping("/libros")
public class LibrosController {
    final LibrosRepository librosRepository;

    public LibrosController(LibrosRepository librosRepository) {
        this.librosRepository = librosRepository;
    }

    @GetMapping("/lista")
    public String listar(Model model, @RequestParam(name = "idCategoria", required = false) Integer idCategoria) {
        List<Libros> listaLibros;
        if(idCategoria !=null){
            listaLibros = librosRepository.findByCategoriaId(idCategoria);
            model.addAttribute("idCatSeleccionada", idCategoria);
        }else{
            listaLibros=librosRepository.findAll();
        }
        model.addAttribute("listaLibros", listaLibros);
        return "libros/listaLibros";
    }
}
