package com.cinema.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class CompraIngressoResponse {
    
    private String mensagem;
    private List<String> assentosComprados;
    private BigDecimal valorTotal;
    private LocalDateTime dataCompra;
    private String nomeCliente;
    
    public CompraIngressoResponse() {}
    
    public CompraIngressoResponse(String mensagem, List<String> assentosComprados, 
                                BigDecimal valorTotal, LocalDateTime dataCompra, String nomeCliente) {
        this.mensagem = mensagem;
        this.assentosComprados = assentosComprados;
        this.valorTotal = valorTotal;
        this.dataCompra = dataCompra;
        this.nomeCliente = nomeCliente;
    }
    
    // Getters e Setters
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    
    public List<String> getAssentosComprados() { return assentosComprados; }
    public void setAssentosComprados(List<String> assentosComprados) { this.assentosComprados = assentosComprados; }
    
    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }
    
    public LocalDateTime getDataCompra() { return dataCompra; }
    public void setDataCompra(LocalDateTime dataCompra) { this.dataCompra = dataCompra; }
    
    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
}

