package com.cinema.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "filmes")
public class Filme {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Título é obrigatório")
    @Column(nullable = false)
    private String titulo;
    
    @Column(columnDefinition = "TEXT")
    private String sinopse;
    
    @NotNull(message = "Duração é obrigatória")
    @Positive(message = "Duração deve ser positiva")
    @Column(nullable = false)
    private Integer duracaoMinutos;
    
    private String genero;
    private String urlPoster;
    
    @Column(name = "data_lancamento")
    private LocalDate dataLancamento;
    
    @Column(name = "classificacao_etaria")
    private String classificacaoEtaria;
    
    private String diretor;
    
    @Column(name = "em_cartaz")
    private Boolean emCartaz = true;
    
    @OneToMany(mappedBy = "filme", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<Sessao> sessoes;
    
    // Construtores
    public Filme() {}
    
    public Filme(String titulo, String sinopse, Integer duracaoMinutos, String genero, 
                 String urlPoster, LocalDate dataLancamento, String classificacaoEtaria, String diretor) {
        this.titulo = titulo;
        this.sinopse = sinopse;
        this.duracaoMinutos = duracaoMinutos;
        this.genero = genero;
        this.urlPoster = urlPoster;
        this.dataLancamento = dataLancamento;
        this.classificacaoEtaria = classificacaoEtaria;
        this.diretor = diretor;
        this.emCartaz = true;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getSinopse() { return sinopse; }
    public void setSinopse(String sinopse) { this.sinopse = sinopse; }
    
    public Integer getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(Integer duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }
    
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    
    public String getUrlPoster() { return urlPoster; }
    public void setUrlPoster(String urlPoster) { this.urlPoster = urlPoster; }
    
    public LocalDate getDataLancamento() { return dataLancamento; }
    public void setDataLancamento(LocalDate dataLancamento) { this.dataLancamento = dataLancamento; }
    
    public String getClassificacaoEtaria() { return classificacaoEtaria; }
    public void setClassificacaoEtaria(String classificacaoEtaria) { this.classificacaoEtaria = classificacaoEtaria; }
    
    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }
    
    public Boolean getEmCartaz() { return emCartaz; }
    public void setEmCartaz(Boolean emCartaz) { this.emCartaz = emCartaz; }
    
    public List<Sessao> getSessoes() { return sessoes; }
    public void setSessoes(List<Sessao> sessoes) { this.sessoes = sessoes; }
}

