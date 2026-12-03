package br.com.agencia.model;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class Pessoa {
    @Column(nullable = false, length = 100)
    private String nome;
    @Column(nullable = false, length = 120)
    private String email;

    protected Pessoa() {
    }

    public Pessoa(String nome, String email) {
        if (nome == null || nome.isBlank() || email == null || email.isBlank())
            throw new IllegalArgumentException("Nome e e-mail são obrigatórios.");
        this.nome = nome.trim();
        this.email = email.trim();
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}
