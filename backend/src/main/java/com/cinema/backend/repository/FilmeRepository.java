package com.cinema.backend.repository;

import com.cinema.backend.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FilmeRepository extends JpaRepository<Filme, Long> {
    
    List<Filme> findByEmCartazTrue();
    
    List<Filme> findByGeneroContainingIgnoreCase(String genero);
    
    List<Filme> findByTituloContainingIgnoreCase(String titulo);
    
    @Query("SELECT f FROM Filme f WHERE f.emCartaz = true ORDER BY f.dataLancamento DESC")
    List<Filme> findFilmesEmCartazOrderByDataLancamento();
}

