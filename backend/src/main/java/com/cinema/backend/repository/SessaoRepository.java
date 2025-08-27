package com.cinema.backend.repository;

import com.cinema.backend.model.Sessao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SessaoRepository extends JpaRepository<Sessao, Long> {
    
    List<Sessao> findByFilmeId(Long filmeId);
    
    @Query("SELECT s FROM Sessao s WHERE s.filme.id = :filmeId AND s.horarioInicio >= :agora ORDER BY s.horarioInicio")
    List<Sessao> findSessoesFuturasByFilme(@Param("filmeId") Long filmeId, @Param("agora") LocalDateTime agora);
}

