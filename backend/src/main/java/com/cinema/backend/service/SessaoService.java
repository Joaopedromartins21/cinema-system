package com.cinema.backend.service;

import com.cinema.backend.model.*;
import com.cinema.backend.repository.*;
import com.cinema.backend.dto.CompraIngressoRequest;
import com.cinema.backend.dto.CompraIngressoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

@Service
public class SessaoService {
    
    @Autowired
    private SessaoRepository sessaoRepository;
    
    @Autowired
    private IngressoRepository ingressoRepository;
    
    public Optional<Sessao> buscarPorId(Long id) {
        return sessaoRepository.findById(id);
    }
    
    public List<Sessao> buscarSessoesPorFilme(Long filmeId) {
        return sessaoRepository.findSessoesFuturasByFilme(filmeId, LocalDateTime.now());
    }
    
    public List<Ingresso> buscarAssentosSessao(Long sessaoId) {
        return ingressoRepository.findBySessaoIdOrderByCodigoAssento(sessaoId);
    }
    
    @Transactional
    public CompraIngressoResponse comprarIngressos(Long sessaoId, CompraIngressoRequest request) {
        Optional<Sessao> sessaoOpt = sessaoRepository.findById(sessaoId);
        if (sessaoOpt.isEmpty()) {
            throw new RuntimeException("Sessão não encontrada");
        }
        
        Sessao sessao = sessaoOpt.get();
        List<String> assentosComprados = new ArrayList<>();
        BigDecimal valorTotal = BigDecimal.ZERO;
        
        // Verificar se todos os assentos estão disponíveis
        for (String codigoAssento : request.getAssentos()) {
            Optional<Ingresso> ingressoOpt = ingressoRepository.findBySessaoIdAndCodigoAssento(sessaoId, codigoAssento);
            if (ingressoOpt.isEmpty()) {
                throw new RuntimeException("Assento " + codigoAssento + " não existe");
            }
            
            Ingresso ingresso = ingressoOpt.get();
            if (ingresso.getStatus() != StatusIngresso.DISPONIVEL) {
                throw new RuntimeException("Assento " + codigoAssento + " não está disponível");
            }
        }
        
        // Comprar os ingressos
        for (String codigoAssento : request.getAssentos()) {
            Ingresso ingresso = ingressoRepository.findBySessaoIdAndCodigoAssento(sessaoId, codigoAssento).get();
            ingresso.setStatus(StatusIngresso.VENDIDO);
            ingresso.setNomeCliente(request.getNomeCliente());
            ingresso.setEmailCliente(request.getEmailCliente());
            ingresso.setDataCompra(LocalDateTime.now());
            
            ingressoRepository.save(ingresso);
            assentosComprados.add(codigoAssento);
            valorTotal = valorTotal.add(sessao.getPreco());
        }
        
        return new CompraIngressoResponse(
            "Ingressos comprados com sucesso!",
            assentosComprados,
            valorTotal,
            LocalDateTime.now(),
            request.getNomeCliente()
        );
    }
}

