package com.cinema.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "sessoes")
public class Sessao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Horário de início é obrigatório")
    @Column(name = "horario_inicio", nullable = false)
    private LocalDateTime horarioInicio;
    
    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser positivo")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;
    
    @Column(name = "tipo_sessao")
    private String tipoSessao;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filme_id", nullable = false)
    @JsonBackReference
    private Filme filme;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sala_id")
    private Sala sala;
    
    @OneToMany(mappedBy = "sessao", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Ingresso> ingressos;
    
    public Sessao() {}
    
    public Sessao(LocalDateTime horarioInicio, BigDecimal preco, String tipoSessao, Filme filme, Sala sala) {
        this.horarioInicio = horarioInicio;
        this.preco = preco;
        this.tipoSessao = tipoSessao;
        this.filme = filme;
        this.sala = sala;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public LocalDateTime getHorarioInicio() { return horarioInicio; }
    public void setHorarioInicio(LocalDateTime horarioInicio) { this.horarioInicio = horarioInicio; }
    
    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
    
    public String getTipoSessao() { return tipoSessao; }
    public void setTipoSessao(String tipoSessao) { this.tipoSessao = tipoSessao; }
    
    public Filme getFilme() { return filme; }
    public void setFilme(Filme filme) { this.filme = filme; }
    
    public Sala getSala() { return sala; }
    public void setSala(Sala sala) { this.sala = sala; }
    
    public List<Ingresso> getIngressos() { return ingressos; }
    public void setIngressos(List<Ingresso> ingressos) { this.ingressos = ingressos; }
}

