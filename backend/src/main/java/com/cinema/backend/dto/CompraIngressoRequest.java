package com.cinema.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class CompraIngressoRequest {
    
    @NotEmpty(message = "Lista de assentos não pode estar vazia")
    private List<String> assentos;
    
    @NotBlank(message = "Nome do cliente é obrigatório")
    private String nomeCliente;
    
    @Email(message = "Email deve ter formato válido")
    @NotBlank(message = "Email do cliente é obrigatório")
    private String emailCliente;
    
    public CompraIngressoRequest() {}
    
    // Getters e Setters
    public List<String> getAssentos() { return assentos; }
    public void setAssentos(List<String> assentos) { this.assentos = assentos; }
    
    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
    
    public String getEmailCliente() { return emailCliente; }
    public void setEmailCliente(String emailCliente) { this.emailCliente = emailCliente; }
}

