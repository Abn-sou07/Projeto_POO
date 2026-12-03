package br.com.agencia.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PIX")
public class TransferenciaBancaria extends FormaPagamento {
    @Column(nullable = true, length = 120)
    private String chavePix;

    protected TransferenciaBancaria() {
        super();
    }

    public TransferenciaBancaria(String chavePix) {
        if (chavePix == null || chavePix.isBlank())
            throw new IllegalArgumentException("Chave Pix obrigatória.");
        this.chavePix = chavePix.trim();
    }

    @Override
    public boolean processarPagamento(double valor) {
        return Double.isFinite(valor) && valor > 0 && chavePix != null && !chavePix.isBlank();
    }

    @Override
    public String getDescricao() {
        return "Pix para a chave " + chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }
}
