package com.cinema.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonBackReference;
import java.time.LocalDateTime;

@Entity
@Table(name = "ingressos", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"sessao_id", "codigo_assento"})
})
public class Ingresso {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Código do assento é obrigatório")
    @Column(name = "codigo_assento", nullable = false)
    private String codigoAssento;
    
    @NotNull(message = "Status é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusIngresso status = StatusIngresso.DISPONIVEL;
    
    @Column(name = "nome_cliente")
    private String nomeCliente;
    
    @Column(name = "email_cliente")
    private String emailCliente;
    
    @Column(name = "data_compra")
    private LocalDateTime dataCompra;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sessao_id", nullable = false)
    @JsonBackReference
    private Sessao sessao;
    
    public Ingresso() {}
    
    public Ingresso(String codigoAssento, Sessao sessao) {
        this.codigoAssento = codigoAssento;
        this.sessao = sessao;
        this.status = StatusIngresso.DISPONIVEL;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCodigoAssento() { return codigoAssento; }
    public void setCodigoAssento(String codigoAssento) { this.codigoAssento = codigoAssento; }
    
    public StatusIngresso getStatus() { return status; }
    public void setStatus(StatusIngresso status) { this.status = status; }
    
    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
    
    public String getEmailCliente() { return emailCliente; }
    public void setEmailCliente(String emailCliente) { this.emailCliente = emailCliente; }
    
    public LocalDateTime getDataCompra() { return dataCompra; }
    public void setDataCompra(LocalDateTime dataCompra) { this.dataCompra = dataCompra; }
    
    public Sessao getSessao() { return sessao; }
    public void setSessao(Sessao sessao) { this.sessao = sessao; }
}

