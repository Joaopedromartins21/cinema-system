package com.cinema.backend.repository;

import com.cinema.backend.model.Ingresso;
import com.cinema.backend.model.StatusIngresso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface IngressoRepository extends JpaRepository<Ingresso, Long> {
    
    List<Ingresso> findBySessaoId(Long sessaoId);
    
    Optional<Ingresso> findBySessaoIdAndCodigoAssento(Long sessaoId, String codigoAssento);
    
    @Query("SELECT i FROM Ingresso i WHERE i.sessao.id = :sessaoId ORDER BY i.codigoAssento")
    List<Ingresso> findBySessaoIdOrderByCodigoAssento(@Param("sessaoId") Long sessaoId);
}

