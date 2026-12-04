package com.example.academia.dto;

public record InscricaoRequest(
        String nome,
        String cpf,
        String telefone,
        String email,
        String unidade,
        String plano,
        String pagamento) {
}
