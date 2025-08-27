package com.cinema.backend.config;

import com.cinema.backend.model.*;
import com.cinema.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private FilmeRepository filmeRepository;
    
    @Autowired
    private SessaoRepository sessaoRepository;
    
    @Autowired
    private IngressoRepository ingressoRepository;
    
    @Override
    public void run(String... args) throws Exception {
        if (filmeRepository.count() == 0) {
            // Criar filmes
            Filme filme1 = new Filme(
                "Vingadores: Ultimato",
                "Os heróis mais poderosos da Terra enfrentam Thanos em uma batalha épica pelo destino do universo.",
                181,
                "Ação/Aventura",
                "https://image.tmdb.org/t/p/w500/or06FN3Dka5tukK1e9sl16pB3iy.jpg",
                LocalDate.of(2019, 4, 25),
                "12 anos",
                "Anthony Russo, Joe Russo"
            );
            
            Filme filme2 = new Filme(
                "Homem-Aranha: Sem Volta Para Casa",
                "Peter Parker precisa lidar com as consequências de sua identidade revelada.",
                148,
                "Ação/Aventura",
                "https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1GPXvft6k4YLjm.jpg",
                LocalDate.of(2021, 12, 16),
                "12 anos",
                "Jon Watts"
            );
            
            Filme filme3 = new Filme(
                "Top Gun: Maverick",
                "Depois de mais de 30 anos de serviço, Pete 'Maverick' Mitchell continua voando.",
                130,
                "Ação/Drama",
                "https://image.tmdb.org/t/p/w500/62HCnUTziyWcpDaBO2i1DX17ljH.jpg",
                LocalDate.of(2022, 5, 27),
                "12 anos",
                "Joseph Kosinski"
            );
            
            filme1 = filmeRepository.save(filme1);
            filme2 = filmeRepository.save(filme2);
            filme3 = filmeRepository.save(filme3);
            
            // Criar sessões (sem salas por enquanto - vamos simplificar)
            LocalDateTime agora = LocalDateTime.now();
            
            Sessao sessao1 = new Sessao();
            sessao1.setHorarioInicio(agora.plusHours(2));
            sessao1.setPreco(new BigDecimal("25.00"));
            sessao1.setTipoSessao("2D Dublado");
            sessao1.setFilme(filme1);
            
            Sessao sessao2 = new Sessao();
            sessao2.setHorarioInicio(agora.plusHours(6));
            sessao2.setPreco(new BigDecimal("30.00"));
            sessao2.setTipoSessao("3D Dublado");
            sessao2.setFilme(filme2);
            
            Sessao sessao3 = new Sessao();
            sessao3.setHorarioInicio(agora.plusHours(4));
            sessao3.setPreco(new BigDecimal("35.00"));
            sessao3.setTipoSessao("IMAX");
            sessao3.setFilme(filme3);
            
            sessao1 = sessaoRepository.save(sessao1);
            sessao2 = sessaoRepository.save(sessao2);
            sessao3 = sessaoRepository.save(sessao3);
            
            // Criar ingressos para cada sessão
            criarIngressosParaSessao(sessao1, 100);
            criarIngressosParaSessao(sessao2, 80);
            criarIngressosParaSessao(sessao3, 100);
        }
    }
    
    private void criarIngressosParaSessao(Sessao sessao, int capacidade) {
        List<Ingresso> ingressos = new ArrayList<>();
        
        char letra = 'A';
        int assentosPorFileira = 10;
        int fileiras = (int) Math.ceil((double) capacidade / assentosPorFileira);
        
        for (int f = 0; f < fileiras; f++) {
            for (int a = 1; a <= assentosPorFileira && (f * assentosPorFileira + a) <= capacidade; a++) {
                String codigoAssento = String.valueOf((char)(letra + f)) + a;
                Ingresso ingresso = new Ingresso(codigoAssento, sessao);
                ingressos.add(ingresso);
            }
        }
        
        ingressoRepository.saveAll(ingressos);
    }
}

