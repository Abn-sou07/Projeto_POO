package br.com.agencia.model;

import jakarta.persistence.*;

@Entity
@Table(name = "servicos_turisticos")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class ServicoTuristico implements ServicoContratavel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected ServicoTuristico() {
    }

    public Long getId() {
        return id;
    }
}
