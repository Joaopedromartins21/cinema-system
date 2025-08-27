package com.cinema.backend.service;

import com.cinema.backend.model.Filme;
import com.cinema.backend.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FilmeService {
    
    @Autowired
    private FilmeRepository filmeRepository;
    
    public List<Filme> listarFilmesEmCartaz() {
        return filmeRepository.findFilmesEmCartazOrderByDataLancamento();
    }
    
    public Optional<Filme> buscarPorId(Long id) {
        return filmeRepository.findById(id);
    }
    
    public Filme salvarFilme(Filme filme) {
        return filmeRepository.save(filme);
    }
}

