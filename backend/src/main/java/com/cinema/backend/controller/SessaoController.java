package com.cinema.backend.controller;

import com.cinema.backend.model.Sessao;
import com.cinema.backend.model.Ingresso;
import com.cinema.backend.service.SessaoService;
import com.cinema.backend.dto.CompraIngressoRequest;
import com.cinema.backend.dto.CompraIngressoResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/sessoes")
@CrossOrigin(origins = "*")
public class SessaoController {
    
    @Autowired
    private SessaoService sessaoService;
    
    @GetMapping
    public ResponseEntity<List<Sessao>> listarSessoes(@RequestParam(required = false) Long filmeId) {
        List<Sessao> sessoes;
        if (filmeId != null) {
            sessoes = sessaoService.buscarSessoesPorFilme(filmeId);
        } else {
            sessoes = List.of(); // Retorna lista vazia se não especificar filme
        }
        return ResponseEntity.ok(sessoes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Sessao> buscarSessaoPorId(@PathVariable Long id) {
        Optional<Sessao> sessao = sessaoService.buscarPorId(id);
        return sessao.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}/assentos")
    public ResponseEntity<List<Ingresso>> buscarAssentosSessao(@PathVariable Long id) {
        try {
            List<Ingresso> assentos = sessaoService.buscarAssentosSessao(id);
            return ResponseEntity.ok(assentos);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/{id}/comprar")
    public ResponseEntity<?> comprarIngressos(@PathVariable Long id, 
                                            @Valid @RequestBody CompraIngressoRequest request) {
        try {
            CompraIngressoResponse response = sessaoService.comprarIngressos(id, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}

