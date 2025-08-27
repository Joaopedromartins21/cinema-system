package com.cinema.backend.controller;

import com.cinema.backend.model.Filme;
import com.cinema.backend.service.FilmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/filmes")
@CrossOrigin(origins = "*")
public class FilmeController {
    
    @Autowired
    private FilmeService filmeService;
    
    @GetMapping
    public ResponseEntity<List<Filme>> listarFilmesEmCartaz() {
        List<Filme> filmes = filmeService.listarFilmesEmCartaz();
        return ResponseEntity.ok(filmes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Filme> buscarFilmePorId(@PathVariable Long id) {
        Optional<Filme> filme = filmeService.buscarPorId(id);
        return filme.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
}

