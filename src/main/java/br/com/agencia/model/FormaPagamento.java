package br.com.agencia.model;

import jakarta.persistence.*;

@Entity
@Table(name = "formas_pagamento")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_pagamento")
public abstract class FormaPagamento implements MetodoPagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected FormaPagamento() {
    }

    public Long getId() {
        return id;
    }
}
